package by.tami.skateservice.service;

import by.tami.grpc.skate.*;
import by.tami.skateservice.exception.BadRequestException;
import by.tami.skateservice.exception.ConflictException;
import by.tami.skateservice.exception.NotFoundException;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
@RequiredArgsConstructor
public class SkateGrpcService extends SkateReservationServiceGrpc.SkateReservationServiceImplBase {

    private final SkateReservationService skateReservationService;

    @Override
    public void releaseSkates(ReleaseSkatesReq request, StreamObserver<ReleaseSkatesRes> responseObserver) {
        try {
            Integer rowsChanged = skateReservationService.releaseSkates(request);

            responseObserver.onNext(ReleaseSkatesRes.newBuilder()
                    .addRowsChanged(rowsChanged)
                    .build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription("Internal error").asRuntimeException());
        }
    }

    @Override
    public void reserveSkates(ReserveSkatesReq request, StreamObserver<ReserveSkatesRes> responseObserver) {
        try {
            List<Long> reservationIds = skateReservationService.reserveSkates(request);

            responseObserver.onNext(ReserveSkatesRes.newBuilder()
                    .addAllSkateIds(reservationIds)
                    .build());
            responseObserver.onCompleted();

        } catch (NotFoundException e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        } catch (BadRequestException e) {
            responseObserver.onError(Status.INVALID_ARGUMENT.withDescription(e.getMessage()).asRuntimeException());
        } catch (ConflictException e) {
            responseObserver.onError(Status.FAILED_PRECONDITION.withDescription(e.getMessage()).asRuntimeException());
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription("Internal error").asRuntimeException());
        }
    }
}
