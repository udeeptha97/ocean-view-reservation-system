package com.oceanview.reservation.controller;

import com.oceanview.reservation.dto.BillDto;
import com.oceanview.reservation.dto.ReservationForm;
import com.oceanview.reservation.entity.Reservation;
import com.oceanview.reservation.exception.BadRequestException;
import com.oceanview.reservation.exception.NotFoundException;
import com.oceanview.reservation.model.RoomType;
import com.oceanview.reservation.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/new")
    public String newReservationForm(Model model) {
        model.addAttribute("reservationForm", new ReservationForm());
        model.addAttribute("roomTypes", RoomType.values());
        return "reservation-form";
    }

    @PostMapping("/new")
    public String createReservation(@Valid @ModelAttribute ReservationForm reservationForm,
                                    BindingResult bindingResult,
                                    Model model) {
        model.addAttribute("roomTypes", RoomType.values());

        if (bindingResult.hasErrors()) {
            return "reservation-form";
        }

        try {
            Reservation saved = reservationService.createReservation(reservationForm);
            return "redirect:/reservations/" + saved.getReservationNumber();
        } catch (BadRequestException ex) {
            model.addAttribute("saveError", ex.getMessage());
            return "reservation-form";
        }
    }

    @GetMapping("/search")
    public String searchForm() {
        return "reservation-search";
    }

    @PostMapping("/search")
    public String searchSubmit(@RequestParam("reservationNumber") String reservationNumber) {
        return "redirect:/reservations/" + reservationNumber.trim();
    }

    @GetMapping("/{reservationNumber}")
    public String details(@PathVariable String reservationNumber, Model model) {
        try {
            Reservation reservation = reservationService.getByReservationNumber(reservationNumber);
            model.addAttribute("r", reservation);
            return "reservation-details";
        } catch (NotFoundException ex) {
            model.addAttribute("message", ex.getMessage());
            return "not-found";
        }
    }

    @GetMapping("/{reservationNumber}/bill")
    public String bill(@PathVariable String reservationNumber, Model model) {
        try {
            BillDto bill = reservationService.calculateBill(reservationNumber);
            model.addAttribute("bill", bill);
            return "bill";
        } catch (RuntimeException ex) {
            model.addAttribute("message", ex.getMessage());
            return "not-found";
        }
    }
}
