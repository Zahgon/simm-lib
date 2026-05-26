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
package com.acadiasoft.im.simm.model.param.commodity;

import com.acadiasoft.im.simm.model.imtree.identifiers.BucketClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.WeightingClass;
import com.acadiasoft.im.simm.model.param.SimmBucketCorrelation;
import com.acadiasoft.im.simm.model.param.SimmSensitivityCorrelation;
import java.math.BigDecimal;

/**
 * @author joe.peterson
 */
public class CommodityCorrelation1d implements SimmBucketCorrelation, SimmSensitivityCorrelation {

    private static final BigDecimal[][] CORRELATIONS = { { // 1
    // 1
    null, // 2
    new BigDecimal("0.33"), // 3
    new BigDecimal("0.21"), // 4
    new BigDecimal("0.27"), // 5
    new BigDecimal("0.29"), // 6
    new BigDecimal("0.21"), // 7
    new BigDecimal("0.48"), // 8
    new BigDecimal("0.16"), // 9
    new BigDecimal("0.41"), // 10
    new BigDecimal("0.23"), // 11
    new BigDecimal("0.18"), // 12
    new BigDecimal("0.02"), // 13
    new BigDecimal("0.21"), // 14
    new BigDecimal("0.19"), // 15
    new BigDecimal("0.15"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.24") }, { // 2
    // 1
    new BigDecimal("0.33"), // 2
    null, // 3
    new BigDecimal("0.94"), // 4
    new BigDecimal("0.94"), // 5
    new BigDecimal("0.89"), // 6
    new BigDecimal("0.21"), // 7
    new BigDecimal("0.19"), // 8
    new BigDecimal("0.13"), // 9
    new BigDecimal("0.21"), // 10
    new BigDecimal("0.21"), // 11
    new BigDecimal("0.41"), // 12
    new BigDecimal("0.27"), // 13
    new BigDecimal("0.31"), // 14
    new BigDecimal("0.29"), // 15
    new BigDecimal("0.21"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.6") }, { // 3
    // 1
    new BigDecimal("0.21"), // 2
    new BigDecimal("0.94"), // 3
    null, // 4
    new BigDecimal("0.91"), // 5
    new BigDecimal("0.85"), // 6
    new BigDecimal("0.12"), // 7
    new BigDecimal("0.2"), // 8
    new BigDecimal("0.09"), // 9
    new BigDecimal("0.19"), // 10
    new BigDecimal("0.2"), // 11
    new BigDecimal("0.36"), // 12
    new BigDecimal("0.18"), // 13
    new BigDecimal("0.22"), // 14
    new BigDecimal("0.23"), // 15
    new BigDecimal("0.23"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.54") }, { // 4
    // 1
    new BigDecimal("0.27"), // 2
    new BigDecimal("0.94"), // 3
    new BigDecimal("0.91"), // 4
    null, // 5
    new BigDecimal("0.84"), // 6
    new BigDecimal("0.14"), // 7
    new BigDecimal("0.24"), // 8
    new BigDecimal("0.13"), // 9
    new BigDecimal("0.21"), // 10
    new BigDecimal("0.19"), // 11
    new BigDecimal("0.39"), // 12
    new BigDecimal("0.25"), // 13
    new BigDecimal("0.23"), // 14
    new BigDecimal("0.27"), // 15
    new BigDecimal("0.18"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.59") }, { // 5
    // 1
    new BigDecimal("0.29"), // 2
    new BigDecimal("0.89"), // 3
    new BigDecimal("0.85"), // 4
    new BigDecimal("0.84"), // 5
    null, // 6
    new BigDecimal("0.15"), // 7
    new BigDecimal("0.17"), // 8
    new BigDecimal("0.09"), // 9
    new BigDecimal("0.16"), // 10
    new BigDecimal("0.21"), // 11
    new BigDecimal("0.38"), // 12
    new BigDecimal("0.28"), // 13
    new BigDecimal("0.28"), // 14
    new BigDecimal("0.27"), // 15
    new BigDecimal("0.18"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.55") }, { // 6
    // 1
    new BigDecimal("0.21"), // 2
    new BigDecimal("0.21"), // 3
    new BigDecimal("0.12"), // 4
    new BigDecimal("0.14"), // 5
    new BigDecimal("0.15"), // 6
    null, // 7
    new BigDecimal("0.33"), // 8
    new BigDecimal("0.53"), // 9
    new BigDecimal("0.26"), // 10
    new BigDecimal("0.09"), // 11
    new BigDecimal("0.21"), // 12
    new BigDecimal("0.04"), // 13
    new BigDecimal("0.11"), // 14
    new BigDecimal("0.1"), // 15
    new BigDecimal("0.09"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.24") }, { // 7
    // 1
    new BigDecimal("0.48"), // 2
    new BigDecimal("0.19"), // 3
    new BigDecimal("0.2"), // 4
    new BigDecimal("0.24"), // 5
    new BigDecimal("0.17"), // 6
    new BigDecimal("0.33"), // 7
    null, // 8
    new BigDecimal("0.31"), // 9
    new BigDecimal("0.72"), // 10
    new BigDecimal("0.24"), // 11
    new BigDecimal("0.14"), // 12
    new BigDecimal("-0.12"), // 13
    new BigDecimal("0.19"), // 14
    new BigDecimal("0.14"), // 15
    new BigDecimal("0.08"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.24") }, { // 8
    // 1
    new BigDecimal("0.16"), // 2
    new BigDecimal("0.13"), // 3
    new BigDecimal("0.09"), // 4
    new BigDecimal("0.13"), // 5
    new BigDecimal("0.09"), // 6
    new BigDecimal("0.53"), // 7
    new BigDecimal("0.31"), // 8
    null, // 9
    new BigDecimal("0.24"), // 10
    new BigDecimal("0.04"), // 11
    new BigDecimal("0.13"), // 12
    new BigDecimal("-0.07"), // 13
    new BigDecimal("0.04"), // 14
    new BigDecimal("0.06"), // 15
    new BigDecimal("0.01"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.16") }, { // 9
    // 1
    new BigDecimal("0.41"), // 2
    new BigDecimal("0.21"), // 3
    new BigDecimal("0.19"), // 4
    new BigDecimal("0.21"), // 5
    new BigDecimal("0.16"), // 6
    new BigDecimal("0.26"), // 7
    new BigDecimal("0.72"), // 8
    new BigDecimal("0.24"), // 9
    null, // 10
    new BigDecimal("0.21"), // 11
    new BigDecimal("0.18"), // 12
    new BigDecimal("-0.07"), // 13
    new BigDecimal("0.12"), // 14
    new BigDecimal("0.12"), // 15
    new BigDecimal("0.1"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.21") }, { // 10
    // 1
    new BigDecimal("0.23"), // 2
    new BigDecimal("0.21"), // 3
    new BigDecimal("0.2"), // 4
    new BigDecimal("0.19"), // 5
    new BigDecimal("0.21"), // 6
    new BigDecimal("0.09"), // 7
    new BigDecimal("0.24"), // 8
    new BigDecimal("0.04"), // 9
    new BigDecimal("0.21"), // 10
    null, // 11
    new BigDecimal("0.14"), // 12
    new BigDecimal("0.11"), // 13
    new BigDecimal("0.11"), // 14
    new BigDecimal("0.1"), // 15
    new BigDecimal("0.07"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.14") }, { // 11
    // 1
    new BigDecimal("0.18"), // 2
    new BigDecimal("0.41"), // 3
    new BigDecimal("0.36"), // 4
    new BigDecimal("0.39"), // 5
    new BigDecimal("0.38"), // 6
    new BigDecimal("0.21"), // 7
    new BigDecimal("0.14"), // 8
    new BigDecimal("0.13"), // 9
    new BigDecimal("0.18"), // 10
    new BigDecimal("0.14"), // 11
    null, // 12
    new BigDecimal("0.28"), // 13
    new BigDecimal("0.3"), // 14
    new BigDecimal("0.25"), // 15
    new BigDecimal("0.18"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.38") }, { // 12
    // 1
    new BigDecimal("0.02"), // 2
    new BigDecimal("0.27"), // 3
    new BigDecimal("0.18"), // 4
    new BigDecimal("0.25"), // 5
    new BigDecimal("0.28"), // 6
    new BigDecimal("0.04"), // 7
    new BigDecimal("-0.12"), // 8
    new BigDecimal("-0.07"), // 9
    new BigDecimal("-0.07"), // 10
    new BigDecimal("0.11"), // 11
    new BigDecimal("0.28"), // 12
    null, // 13
    new BigDecimal("0.18"), // 14
    new BigDecimal("0.18"), // 15
    new BigDecimal("0.08"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.21") }, { // 13
    // 1
    new BigDecimal("0.21"), // 2
    new BigDecimal("0.31"), // 3
    new BigDecimal("0.22"), // 4
    new BigDecimal("0.23"), // 5
    new BigDecimal("0.28"), // 6
    new BigDecimal("0.11"), // 7
    new BigDecimal("0.19"), // 8
    new BigDecimal("0.04"), // 9
    new BigDecimal("0.12"), // 10
    new BigDecimal("0.11"), // 11
    new BigDecimal("0.3"), // 12
    new BigDecimal("0.18"), // 13
    null, // 14
    new BigDecimal("0.34"), // 15
    new BigDecimal("0.16"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.34") }, { // 14
    // 1
    new BigDecimal("0.19"), // 2
    new BigDecimal("0.29"), // 3
    new BigDecimal("0.23"), // 4
    new BigDecimal("0.27"), // 5
    new BigDecimal("0.27"), // 6
    new BigDecimal("0.1"), // 7
    new BigDecimal("0.14"), // 8
    new BigDecimal("0.06"), // 9
    new BigDecimal("0.12"), // 10
    new BigDecimal("0.1"), // 11
    new BigDecimal("0.25"), // 12
    new BigDecimal("0.18"), // 13
    new BigDecimal("0.34"), // 14
    null, // 15
    new BigDecimal("0.13"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.26") }, { // 15
    // 1
    new BigDecimal("0.15"), // 2
    new BigDecimal("0.21"), // 3
    new BigDecimal("0.23"), // 4
    new BigDecimal("0.18"), // 5
    new BigDecimal("0.18"), // 6
    new BigDecimal("0.09"), // 7
    new BigDecimal("0.08"), // 8
    new BigDecimal("0.01"), // 9
    new BigDecimal("0.1"), // 10
    new BigDecimal("0.07"), // 11
    new BigDecimal("0.18"), // 12
    new BigDecimal("0.08"), // 13
    new BigDecimal("0.16"), // 14
    new BigDecimal("0.13"), // 15
    null, // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.21") }, { // 16
    // 1
    new BigDecimal("0"), // 2
    new BigDecimal("0"), // 3
    new BigDecimal("0"), // 4
    new BigDecimal("0"), // 5
    new BigDecimal("0"), // 6
    new BigDecimal("0"), // 7
    new BigDecimal("0"), // 8
    new BigDecimal("0"), // 9
    new BigDecimal("0"), // 10
    new BigDecimal("0"), // 11
    new BigDecimal("0"), // 12
    new BigDecimal("0"), // 13
    new BigDecimal("0"), // 14
    new BigDecimal("0"), // 15
    new BigDecimal("0"), // 16
    null, // 17
    new BigDecimal("0") }, { // 17
    // 1
    new BigDecimal("0.24"), // 2
    new BigDecimal("0.6"), // 3
    new BigDecimal("0.54"), // 4
    new BigDecimal("0.59"), // 5
    new BigDecimal("0.55"), // 6
    new BigDecimal("0.24"), // 7
    new BigDecimal("0.24"), // 8
    new BigDecimal("0.16"), // 9
    new BigDecimal("0.21"), // 10
    new BigDecimal("0.14"), // 11
    new BigDecimal("0.38"), // 12
    new BigDecimal("0.21"), // 13
    new BigDecimal("0.34"), // 14
    new BigDecimal("0.26"), // 15
    new BigDecimal("0.21"), // 16
    new BigDecimal("0"), // 17
    null } };

    private static final BigDecimal[] INTRA_BUCKET = { // 1
    new BigDecimal("0.84"), // 2
    new BigDecimal("0.98"), // 3
    new BigDecimal("0.96"), // 4
    new BigDecimal("0.97"), // 5
    new BigDecimal("0.98"), // 6
    new BigDecimal("0.88"), // 7
    new BigDecimal("0.98"), // 8
    new BigDecimal("0.49"), // 9
    new BigDecimal("0.8"), // 10
    new BigDecimal("0.46"), // 11
    new BigDecimal("0.55"), // 12
    new BigDecimal("0.46"), // 13
    new BigDecimal("0.66"), // 14
    new BigDecimal("0.18"), // 15
    new BigDecimal("0.21"), // 16
    new BigDecimal("0"), // 17
    new BigDecimal("0.36") };

    @Override
    public BigDecimal getSensitivityCorrelation(WeightingClass si, WeightingClass sk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBucketCorrelation(BucketClass bi, BucketClass bk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
