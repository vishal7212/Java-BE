package com.example.demo.service;


import com.example.demo.Model.Hotel;
import com.example.demo.exception.HotelNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HotelService {

    List<Hotel> hotelList = new ArrayList<>();
    Map<String, Hotel> hotelMap = new HashMap<>();

    public String deleteHotelById(String id) {
        Hotel hotel = getHotelbyId(id);
        hotelList.remove(hotel);
        hotelMap.remove(id);
         return "Deleted";

    }

    public void createHotel(Hotel hotel) {
        hotelList.add(hotel);
        hotelMap.put(hotel.getId(),hotel);

    }

    public Hotel getHotelbyId(String id) {

        if(ObjectUtils.isEmpty(hotelMap.get(id))){
            throw new HotelNotFoundException("Hotel Not found");
        }

        return hotelMap.get(id);
    }


    public List<Hotel> getAllHotels() {
        return hotelList;
    }

    public void updateHotel(Hotel updatedHotel) {

        Hotel existingHotel =getHotelbyId(updatedHotel.getId());
        hotelList.remove(existingHotel);
        hotelList.add(updatedHotel);
        hotelMap.put(updatedHotel.getId(), updatedHotel);


    }
}
