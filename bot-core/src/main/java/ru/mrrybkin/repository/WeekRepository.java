package ru.mrrybkin.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mrrybkin.entity.Week;

/** Repository для {@link Week} */
public interface WeekRepository extends JpaRepository<Week, Long> {}
