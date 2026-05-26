/*
 * Copyright (c) 2022 Acadia, Inc.
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *                            
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *                            
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.acadiasoft.im.schedule.models;

import com.acadiasoft.im.base.fx.FxRate;
import java.math.BigDecimal;

public interface ScheduleSensitivity extends ScheduleNotional, SchedulePv {

    static ScheduleSensitivity of(String tradeId, String notional, String notionalCurrency, String productClass, String riskType, String valuationDate, String endDate, String amount, String amountCurrency, String amountUsd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ScheduleSensitivity of(String tradeId, String productClass, String riskType, String valuationDate, String endDate, String amount, String amountCurrency, String amountUsd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ScheduleSensitivity of(ScheduleIdentifier identifier, BigDecimal amountUsd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getTradeNotionalAsString();

    String getTradeCurrency();

    String TRADE_NOTIONAL_NOT_PRESENT = "The 'tradeNotional' is missing when it was expected to be present";

    String TRADE_CURRENCY_NOT_PRESENT = "The 'tradeCurrency' is missing when it was expected to be present";

    default BigDecimal getTradeNotional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BigDecimal getTradeNotionalInUsd(FxRate fx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean tradeNotionalIsSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
