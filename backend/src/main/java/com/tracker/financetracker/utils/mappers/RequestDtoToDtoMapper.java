package com.tracker.financetracker.utils.mappers;

import com.tracker.financetracker.dto.*;
import com.tracker.financetracker.dto.request.*;
import com.tracker.financetracker.utils.mappers.interfaces.Mapper;
import lombok.experimental.UtilityClass;

@UtilityClass
public class RequestDtoToDtoMapper {

    public static final Mapper<CategoryRequestDto, CategoryDto> categoryMapper =
            (CategoryRequestDto dto) -> new CategoryDto(dto.categoryType(), dto.name());

    public static final Mapper<OperationRequestDto, OperationDto> operationMapper =
            (OperationRequestDto dto) -> new OperationDto(
                    dto.amount(),
                    dto.isIncome(),
                    dto.walletName(),
                    dto.categoryName(),
                    dto.description(),
                    dto.createdAt()
            );

    public static final Mapper<WalletRequestDto, WalletDto> walletMapper =
            (WalletRequestDto dto) -> new WalletDto(
                    dto.id(),
                    dto.username(),
                    dto.balance(),
                    dto.expenses(),
                    dto.name(),
                    dto.countOfOperation()
            );

    public static final Mapper<UserRequestDto, UserDto> userMapper =
            (UserRequestDto dto) -> new UserDto(dto.username(), dto.email());

    public static final Mapper<ScheduledPaymentRequestDto, ScheduledPaymentDto> scheduledPaymentMapper =
            (ScheduledPaymentRequestDto dto) -> new ScheduledPaymentDto(
                    dto.id(),
                    dto.username(),
                    dto.walletName(),
                    dto.categoryName(),
                    dto.dayOfFirstPayment(),
                    dto.period(),
                    dto.isPayed(),
                    dto.createdAt()
            );

    public static CategoryDto mapCategoryRequestDtoToDto(CategoryRequestDto categoryRequestDto) {
        return categoryMapper.map(categoryRequestDto);
    }

    public static OperationDto mapOperationRequestDtoToDto(OperationRequestDto operationRequestDto) {
        return operationMapper.map(operationRequestDto);
    }

    public static WalletDto mapWalletRequestDtoToDto(WalletRequestDto walletRequestDto) {
        return walletMapper.map(walletRequestDto);
    }

    public static UserDto mapUserRequestDtoToDto(UserRequestDto userRequestDto) {
        return userMapper.map(userRequestDto);
    }

    public static ScheduledPaymentDto mapScheduledPaymentRequestDtoToDto(ScheduledPaymentRequestDto scheduledPaymentRequestDto) {
        return scheduledPaymentMapper.map(scheduledPaymentRequestDto);
    }
}
