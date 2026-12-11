package by.tami.ticketservice.repository;

import by.tami.ticketservice.model.Ticket;
import by.tami.ticketservice.model.TicketStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    @Modifying
    @Query("""
            UPDATE Ticket t SET t.status = :to
            WHERE t.id in :ids AND t.status = :from
            """)
    void updateStatus(Collection<Long> ids, TicketStatus from, TicketStatus to);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Ticket> findTop100ByStatusAndExpiresAtBefore(TicketStatus status, Instant now);

    /* for "cancellation" we need to make sure that the user owns the ticket */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT t FROM Ticket t WHERE t.id = :id AND t.userId = :userId")
    Optional<Ticket> findByIdForCancelling(Long id, Long userId);

    List<Ticket> userId(Long userId);
}
