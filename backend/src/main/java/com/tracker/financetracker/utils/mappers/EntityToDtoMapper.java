package com.tracker.financetracker.utils.mappers;

import com.tracker.financetracker.domain.entity.*;
import com.tracker.financetracker.dto.*;
import com.tracker.financetracker.utils.mappers.interfaces.Mapper;
import lombok.experimental.UtilityClass;

@UtilityClass
public class EntityToDtoMapper {

    public static final Mapper<CategoryEntity, CategoryDto> categoryEntityToDtoMapper =
            (CategoryEntity entity) -> new CategoryDto(entity.getType(), entity.getName());

    public static final Mapper<OperationEntity, OperationDto> operationEntityToDtoMapper =
            (OperationEntity entity) -> new OperationDto(
                    entity.getAmount(),
                    entity.getIsIncome(),
                    entity.getWalletEntity().getName(),
                    entity.getCategoryEntity().getName(),
                    entity.getDescription(),
                    entity.getCreatedAt()
            );

    public static final Mapper<ScheduledPaymentEntity, ScheduledPaymentDto> scheduledPaymentEntityToDtoMapper =
            (ScheduledPaymentEntity entity) -> new ScheduledPaymentDto(
                    entity.getId(),
                    entity.getUserEntity().getUsername(),
                    entity.getWalletEntity().getName(),
                    entity.getCategoryEntity().getName(),
                    entity.getDayOfFirstPayment(),
                    entity.getPeriod(),
                    entity.getIsPayed(),
                    entity.getCreatedAt()
            );

    public static final Mapper<UserEntity, UserDto> userEntityToDtoMapper =
            (UserEntity entity) -> new UserDto(
                    entity.getUsername(),
                    entity.getEmail()
            );

    public static final Mapper<WalletEntity, WalletDto> walletEntityToDtoMapper =
            (WalletEntity entity) -> new WalletDto(
                    entity.getId(),
                    entity.getUserEntity().getUsername(),
                    entity.getBalance(),
                    entity.getExpenses(),
                    entity.getName(),
                    (long) entity.getOperationEntities().size()
            );

    public static CategoryDto mapCategoryEntityToDto(CategoryEntity categoryEntity) {
        return categoryEntityToDtoMapper.map(categoryEntity);
    }

    public static OperationDto mapOperationEntityToDto(OperationEntity operationEntity) {
        return operationEntityToDtoMapper.map(operationEntity);
    }

    public static ScheduledPaymentDto mapScheduledPaymentEntityToDto(ScheduledPaymentEntity scheduledPaymentEntity) {
        return scheduledPaymentEntityToDtoMapper.map(scheduledPaymentEntity);
    }

    public static UserDto mapUserEntityToDto(UserEntity userEntity) {
        return userEntityToDtoMapper.map(userEntity);
    }

    public static UserForAdminDto mapUserEntityToForAdminDto(UserEntity userEntity) {
        return new UserForAdminDto(userEntity.getId(), userEntity.getUsername());
    }

    public static WalletDto mapWalletEntityToDto(WalletEntity walletEntity) {
        return walletEntityToDtoMapper.map(walletEntity);
    }
}
