package com.example.demo.controller;


import com.example.demo.Model.Hotel;
import com.example.demo.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    HotelService hotelService;


    @PostMapping("/create")
    public void createHotel(@Valid @RequestBody Hotel hotel,BindingResult bindingResult){
       if( bindingResult.hasErrors()){
         throw new RuntimeException("Rquest not Valid");
        }
        hotelService.createHotel(hotel);

    }

    @GetMapping ("/id/{id}")
    public Hotel getHotelById(@PathVariable String id){

         return hotelService.getHotelbyId(id);

    }
    @GetMapping("/getAll")
    public List<Hotel> getAllHotels(){
        return hotelService.getAllHotels();
    }


    @DeleteMapping("/remove/id/{id}")
    public String deleteHotelById(@PathVariable  String id){
            return hotelService.deleteHotelById(id);
    }


    @PutMapping("/update")
    public void updateHotel(@RequestBody Hotel hotel){
         hotelService.updateHotel(hotel);
    }

}
