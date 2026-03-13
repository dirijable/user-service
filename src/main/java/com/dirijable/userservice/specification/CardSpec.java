package com.dirijable.userservice.specification;

import com.dirijable.userservice.db.entity.Card;
import com.dirijable.userservice.dto.filter.NameFilter;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class CardSpec {

    public static Specification<Card> filterBy(NameFilter filter) {
        return Specification.where(filterByUserName(filter.name()))
                .and(filterByUserSurname(filter.surname()));
    }

    public static Specification<Card> filterByUserName(String name) {
        return ((root, query, cb) -> name == null
                ? null
                : cb.equal(root.get("user").get("name"), name));
    }

    public static Specification<Card> filterByUserSurname(String surname) {
        return ((root, query, cb) -> surname == null
                ? null
                : cb.equal(root.get("user").get("surname"), surname));
    }
}
