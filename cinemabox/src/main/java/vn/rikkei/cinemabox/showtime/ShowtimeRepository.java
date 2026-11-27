package vn.rikkei.cinemabox.showtime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ShowtimeRepository extends JpaRepository<Showtime, Long> {
    @Query("""
            SELECT new vn.rikkei.cinemabox.showtime.ShowtimeResponse(
                s.id, m.title, r.name, s.startTime, s.price, s.availableSeats)
            FROM Showtime s
            JOIN s.movie m
            JOIN s.room r
            WHERE s.id = :id
            """)
    Optional<ShowtimeResponse> findDetailById(@Param("id") Long id);
}
