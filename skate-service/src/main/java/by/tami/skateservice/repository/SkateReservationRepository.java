package by.tami.skateservice.repository;

import by.tami.skateservice.model.ReservationStatus;
import by.tami.skateservice.model.SkateReservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface SkateReservationRepository extends JpaRepository<SkateReservation, Long> {

    @Modifying
    @Query("""
            update SkateReservation r set r.status = ReservationStatus.EXPIRED
            where r.status = ReservationStatus.RESERVED and r.reservedUntil < :now
            """)
    void expireOverdue(Instant now);

    @Modifying
    @Query("""
        UPDATE SkateReservation r SET r.status = :to
        WHERE r.ticketId IN :ticketIds AND r.status = :from
        """)
    int changeStatusByTickets(List<Long> ticketIds, ReservationStatus from, ReservationStatus to);

    default int releaseSkates(List<Long> ticketIds) {
        return changeStatusByTickets(ticketIds, ReservationStatus.RESERVED, ReservationStatus.RELEASED);
    }
}
