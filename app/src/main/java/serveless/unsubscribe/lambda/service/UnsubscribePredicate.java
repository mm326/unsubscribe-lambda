package serveless.unsubscribe.lambda.service;

import jakarta.inject.Singleton;
import serveless.unsubscribe.lambda.dto.Header;

import java.util.function.Predicate;

@Singleton
public class UnsubscribePredicate implements Predicate<Header> {
    @Override
    public boolean test(Header header) {
        return "List-Unsubscribe".equalsIgnoreCase(header.getName());
    }
}
