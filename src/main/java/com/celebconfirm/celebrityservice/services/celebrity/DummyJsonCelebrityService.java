package com.celebconfirm.celebrityservice.services.celebrity;

import com.celebconfirm.celebrityservice.clients.DummyJsonClient;
import com.celebconfirm.celebrityservice.dtos.DummyJsonUserDto;
import com.celebconfirm.celebrityservice.exceptions.CelebrityNotFoundException;

import com.celebconfirm.celebrityservice.models.Celebrity;
import com.celebconfirm.celebrityservice.models.CelebrityCategory;
import com.celebconfirm.celebrityservice.models.Status;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@ConditionalOnProperty(name = "celebrity.source", havingValue = "dummyjson")
public class DummyJsonCelebrityService implements ICelebrityService {

    private static final int FETCH_LIMIT = 100;

    private final DummyJsonClient client;

    public DummyJsonCelebrityService(DummyJsonClient client) {
        this.client = client;
    }

    @Override
    public List<Celebrity> getAllCelebrities(String city) {
        List<Celebrity> result = new ArrayList<>();
        for (DummyJsonUserDto user : client.getUsers(FETCH_LIMIT)) {
            Celebrity celebrity = from(user);
            if (city == null || city.equalsIgnoreCase(celebrity.getCity())) {
                result.add(celebrity);
            }
        }
        return result;
    }

    @Override
    public Celebrity getCelebrityById(UUID id) {
        DummyJsonUserDto user = client.getUser(toDummyJsonId(id));
        if (user == null) {
            throw new CelebrityNotFoundException(id);
        }
        return from(user);
    }

    @Override
    public Celebrity createCelebrity(Celebrity celebrity) {
        return from(client.addUser(from(celebrity)));
    }

    @Override
    public Celebrity replaceCelebrity(UUID id, Celebrity celebrity) {
        DummyJsonUserDto updated = client.updateUser(toDummyJsonId(id), from(celebrity));
        if (updated == null) {
            throw new CelebrityNotFoundException(id);
        }
        return from(updated);
    }

    @Override
    public void deleteCelebrity(UUID id) {
        if (!client.deleteUser(toDummyJsonId(id))) {
            throw new CelebrityNotFoundException(id);
        }
    }

    @Override
    public boolean existsByCategoryId(UUID categoryId) {
        return false;
    }

    private Celebrity from(DummyJsonUserDto user) {
        Celebrity celebrity = new Celebrity();
        celebrity.setId(new UUID(0L, user.getId()));
        celebrity.setName(join(user.getFirstName(), user.getLastName()));
        celebrity.setProfileImageUrl(user.getImage());
        celebrity.setEmail(user.getEmail());
        if (user.getAddress() != null) {
            celebrity.setCity(user.getAddress().getCity());
        }
        if (user.getCompany() != null) {
            celebrity.setBio(user.getCompany().getTitle());
        }
        CelebrityCategory category = new CelebrityCategory();
        category.setName("Influencer");
        celebrity.setCategory(category);
        celebrity.setStatus(Status.ACTIVE);
        return celebrity;
    }

    private DummyJsonUserDto from(Celebrity celebrity) {
        DummyJsonUserDto user = new DummyJsonUserDto();
        String name = celebrity.getName() == null ? "" : celebrity.getName().trim();
        int space = name.indexOf(' ');
        user.setFirstName(space < 0 ? name : name.substring(0, space));
        user.setLastName(space < 0 ? "" : name.substring(space + 1));
        user.setImage(celebrity.getProfileImageUrl());
        user.setEmail(celebrity.getEmail());
        return user;
    }

    // DummyJSON ids are numbers, so they live in the low half of a UUID with a zero high half
    private Long toDummyJsonId(UUID id) {
        if (id.getMostSignificantBits() != 0L || id.getLeastSignificantBits() <= 0L) {
            throw new CelebrityNotFoundException(id);
        }
        return id.getLeastSignificantBits();
    }

    private String join(String first, String last) {
        return ((first == null ? "" : first) + " " + (last == null ? "" : last)).trim();
    }
}
