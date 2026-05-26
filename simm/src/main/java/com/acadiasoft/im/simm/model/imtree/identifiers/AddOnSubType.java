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
package com.acadiasoft.im.simm.model.imtree.identifiers;

import com.acadiasoft.im.base.model.imtree.MarginIdentifier;
import org.apache.commons.lang3.StringUtils;
import java.util.function.Supplier;
import java.util.stream.Stream;

public enum AddOnSubType implements MarginIdentifier {

    //
    FIXED_AMOUNT("AddOnFixed"),
    //
    NOTIONAL("AddOnNotional"),
    //
    NOTIONAL_FACTOR("AddOnFactor"),
    PRODUCT_MULTIPLIER("AddOnMultiplier");

    // ADD ON PARAMETER'S RISK TYPES
    public static final String ADD_ON_FIXED_AMOUNT = "Param_AddOnFixedAmount";

    public static final String ADD_ON_NOTIONAL = "Notional";

    public static final String ADD_ON_NOTIONAL_FACTOR = "Param_AddOnNotionalFactor";

    public static final String ADD_ON_PRODUCT_MULTIPLIER = "Param_ProductClassMultiplier";

    public static final Supplier<Stream<String>> ADD_ON_TYPES_LIST = () -> //
    Stream.//
    of(//
    ADD_ON_FIXED_AMOUNT, //
    ADD_ON_NOTIONAL, //
    ADD_ON_NOTIONAL_FACTOR, //
    ADD_ON_PRODUCT_MULTIPLIER);

    private String label;

    AddOnSubType(String label) {
        this.label = label;
    }

    @Override
    public String getMarginIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAddOnSubType(String riskType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AddOnSubType determineAddOnType(String riskType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
