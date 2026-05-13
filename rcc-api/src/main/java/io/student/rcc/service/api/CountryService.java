package io.student.rcc.service.api;

import io.student.rcc.model.CountryJson;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CountryService {
  Page<CountryJson> all(String name, Pageable pageable);

  CountryJson findCountryByName(String name);

  CountryJson findCountryById(String id);
}
