package com.tracker.financetracker.utils.mappers;


import com.tracker.financetracker.dto.*;
import com.tracker.financetracker.dto.response.*;
import com.tracker.financetracker.utils.mappers.interfaces.Mapper;
import lombok.experimental.UtilityClass;



@UtilityClass
public class DtoToResponseDtoMapper {

    public static final Mapper<CategoryDto, CategoryResponseDto> categoryMapper =
            (CategoryDto dto) -> new CategoryResponseDto(dto.name());

    public static final Mapper<OperationDto, OperationResponseDto> operationMapper =
            (OperationDto dto) -> new OperationResponseDto(
                    dto.amount(),
                    dto.isIncome(),
                    dto.walletName(),
                    dto.categoryName(),
                    dto.description(),
                    dto.createdAt()
            );

    public static final Mapper<WalletDto, WalletResponseDto> walletMapper =
            (WalletDto dto) -> new WalletResponseDto(
                    dto.id(),
                    dto.username(),
                    dto.balance(),
                    dto.expenses(),
                    dto.name(),
                    dto.countOfOperation()
            );

    public static final Mapper<UserDto, UserResponseDto> userMapper =
            (UserDto dto) -> new UserResponseDto(dto.username(), dto.email());

    public static final Mapper<ScheduledPaymentDto, ScheduledPaymentResponseDto> scheduledPaymentMapper =
            (ScheduledPaymentDto dto) -> new ScheduledPaymentResponseDto(
                    dto.username(),
                    dto.walletName(),
                    dto.categoryName(),
                    dto.dayOfFirstPayment(),
                    dto.period(),
                    dto.isPayed(),
                    dto.createdAt()
            );

    public static CategoryResponseDto mapCategoryDtoToResponse(CategoryDto categoryDto) {
        return categoryMapper.map(categoryDto);
    }

    public static OperationResponseDto mapOperationDtoToResponse(OperationDto operationDto) {
        return operationMapper.map(operationDto);
    }

    public static WalletResponseDto mapWalletDtoToResponse(WalletDto walletDto) {
        return walletMapper.map(walletDto);
    }

    public static UserResponseDto mapUserDtoToResponse(UserDto userDto) {
        return userMapper.map(userDto);
    }

    public static ScheduledPaymentResponseDto mapScheduledPaymentDtoToResponse(ScheduledPaymentDto scheduledPaymentDto) {
        return scheduledPaymentMapper.map(scheduledPaymentDto);
    }
}
