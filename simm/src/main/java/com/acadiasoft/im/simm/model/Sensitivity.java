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
package com.acadiasoft.im.simm.model;

import com.acadiasoft.im.base.model.amount.CurrencyAmount;
import com.acadiasoft.im.simm.config.SimmConfig;
import com.acadiasoft.im.simm.model.imtree.identifiers.AddOnSubType;
import com.acadiasoft.im.simm.model.imtree.identifiers.SensitivityClass;
import java.math.BigDecimal;

/**
 * @author joe.peterson
 */
public interface Sensitivity extends SensitivityIdentifier, CurrencyAmount, ProductMultiplier, Notional, NotionalFactor, FixedAmount {

    // ------------------- static creation methods ---------------------------------
    static Sensitivity of(String productClass, String riskType, String qualifier, String bucket, String label1, String label2, String amount, String amountCurrency, String amountUsd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Sensitivity fromIdentifier(SensitivityIdentifier id, BigDecimal amountUsd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Sensitivity curvatureFromVega(Sensitivity vega, SimmConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------- mapping default methods ---------------------------------
    String BAD_CALL = "Risk type was not 'Param_AddOnNotionalFactor' or 'Notional' as it was expected to be: [%s]";

    default BigDecimal getAmount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String getNotionalProduct() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void checkAmountBasedOnRiskType(String amount, String amountCurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
