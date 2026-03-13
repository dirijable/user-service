package com.dirijable.userservice.specification;

import com.dirijable.userservice.db.entity.User;
import com.dirijable.userservice.dto.filter.NameFilter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class UserSpec {

    public static Specification<User> filterBy(NameFilter filter) {
        return Specification.where(filterByName(filter.name()))
                .and(filterBySurname(filter.surname()));
    }


    public static Specification<User> filterByName(String name) {
        return (rt, cq, cb) -> name == null
                ? null
                : cb.equal(rt.get("name"), name);
    }

    public static Specification<User> filterBySurname(String surname) {
        return (rt, cq, cb) -> surname == null
                ? null
                : cb.equal(rt.get("surname"), surname);
    }
}
