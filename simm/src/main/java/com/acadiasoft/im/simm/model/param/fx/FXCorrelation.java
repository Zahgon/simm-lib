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
package com.acadiasoft.im.simm.model.param.fx;

import static com.acadiasoft.im.simm.model.param.fx.FXCurrencyVolatility.REGULAR_VOLATILITY;
import com.acadiasoft.im.simm.model.imtree.identifiers.BucketClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.WeightingClass;
import com.acadiasoft.im.simm.model.param.SimmBucketCorrelation;
import com.acadiasoft.im.simm.model.param.SimmFxSensitivityCorrelation;
import java.math.BigDecimal;

/**
 * @author joe.peterson
 */
public class FXCorrelation implements SimmBucketCorrelation, SimmFxSensitivityCorrelation {

    public static final BigDecimal CORRELATION = new BigDecimal("0.5");

    private static final BigDecimal[][] HIGH_CALC_CURRENCY_CORRELATIONS = { { // High
    // High
    new BigDecimal("0.5"), // Regular
    new BigDecimal("0.54") }, { // Regular
    // High
    new BigDecimal("0.54"), // Regular
    new BigDecimal("0.85") } };

    private static final BigDecimal[][] REGULAR_CALC_CURRENCY_CORRELATIONS = { { // High
    // High
    new BigDecimal("0.42"), // Regular
    new BigDecimal("0.27") }, { // Regular
    // High
    new BigDecimal("0.27"), // Regular
    new BigDecimal("0.5") } };

    @Override
    public BigDecimal getSensitivityCorrelation(WeightingClass si, WeightingClass sk, String calculationCurrency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal getBucketCorrelation(String calculationCurrency, int siBucket, int skBucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal getBucketCorrelation(String calculationCurrency, BucketClass bi, BucketClass bk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Deprecated
    public BigDecimal getBucketCorrelation(BucketClass bi, BucketClass bk) {
        throw new UnsupportedOperationException();
    }
}
