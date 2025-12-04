package com.oath.domain.place.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.oath.domain.place.Place;

@Repository
public interface PlaceRepository extends JpaRepository<Place, Long> {

    /**
     * 이름으로 장소 검색 (부분 일치)
     */
    List<Place> findByNameContaining(String keyword);

    /**
     * 카테고리별 장소 조회
     */
    List<Place> findByCategory(String category);

    /**
     * 이름으로 정확히 일치하는 장소 조회
     */
    List<Place> findByName(String name);
}
