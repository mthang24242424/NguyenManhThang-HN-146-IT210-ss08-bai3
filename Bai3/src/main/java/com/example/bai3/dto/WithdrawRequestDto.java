package com.example.bai3.dto;

import com.example.bai3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.Min;

public class WithdrawRequestDto {

    @Min(value = 50000, message = "Số tiền rút tối thiểu là 50.000 VNĐ")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
