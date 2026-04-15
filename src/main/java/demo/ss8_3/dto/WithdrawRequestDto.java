package demo.ss8_3.dto;

import demo.ss8_3.annotation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {
    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
