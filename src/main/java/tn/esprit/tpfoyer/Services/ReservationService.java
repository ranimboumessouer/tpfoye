package tn.esprit.tpfoyer.Services;

import tn.esprit.tpfoyer.entity.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation addReservation(Reservation reservation);
    Reservation updateReservation(Reservation reservation);
    List<Reservation> findAllReservations();
    Reservation findReservationById(String id);
    void deleteReservation(String id);
}
