package com.VillaBooking.early.application.services.bookingServicesImpl;

import com.VillaBooking.early.application.dto.bookingDto.BookingResDto;
import com.VillaBooking.early.application.mapper.bookingMapper.BookingResMapping;
import com.VillaBooking.early.application.portIn.bookingPortIn.FindBookingByUserIdPortIn;
import com.VillaBooking.early.domain.model.booking.Booking;
import com.VillaBooking.early.domain.model.page.PageResponse;
import com.VillaBooking.early.domain.portOut.BookingRepositoryPortOut;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional(readOnly = true)
@AllArgsConstructor
public class FindBookingByUserIdServiceImplApp implements FindBookingByUserIdPortIn {
    public BookingRepositoryPortOut bookingRepositoryPortOut;

    @Override
    public PageResponse<BookingResDto> execute(Long userId, int page, int size) {

        PageResponse<Booking> bookingResDtoList = this.bookingRepositoryPortOut.findByUserId(userId, page, size);

        List<BookingResDto>dtoList = bookingResDtoList
                .getContent()
                .stream()
                .map(BookingResMapping::toResponse)
                .toList();

        return new PageResponse<>(
                dtoList,
                bookingResDtoList.getPageNumber(),
                bookingResDtoList.getPageSize(),
                bookingResDtoList.getTotalElements(),
                bookingResDtoList.getTotalPages(),
                bookingResDtoList.isLast()
        );
    }
}
