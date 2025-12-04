package com.oath.domain.place.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.oath.common.exception.Exception404;
import com.oath.domain.place.Place;
import com.oath.domain.place.repository.PlaceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class PlaceService {

    private final PlaceRepository placeRepository;

    /**
     * 전체 장소 목록 조회
     */
    @Transactional(readOnly = true)
    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }

    /**
     * 장소 상세 조회
     */
    @Transactional(readOnly = true)
    public Place getPlace(Long id) {
        return placeRepository.findById(id).orElseThrow(() -> new Exception404("장소를 찾을 수 없습니다."));
    }

    /**
     * 장소 검색 (이름으로)
     */
    @Transactional(readOnly = true)
    public List<Place> searchPlaces(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllPlaces();
        }
        return placeRepository.findByNameContaining(keyword);
    }

    /**
     * 카테고리별 장소 조회
     */
    @Transactional(readOnly = true)
    public List<Place> getPlacesByCategory(String category) {
        return placeRepository.findByCategory(category);
    }

    /**
     * 장소 생성 (관리자용)
     */
    public Place createPlace(String name, String address, Double latitude, Double longitude,
            String category, String phone, String description) {
        Place place =
                Place.builder().name(name).address(address).latitude(latitude).longitude(longitude)
                        .category(category).phone(phone).description(description).build();

        return placeRepository.save(place);
    }

    /**
     * 장소 수정 (관리자용)
     */
    public Place updatePlace(Long id, String name, String address, String category, String phone,
            String description) {
        Place place = getPlace(id);
        place.update(name, address, category, phone, description);
        return place;
    }

    /**
     * 장소 삭제 (관리자용)
     */
    public void deletePlace(Long id) {
        Place place = getPlace(id);
        placeRepository.delete(place);
    }
}
