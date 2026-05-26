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
package com.acadiasoft.im.simm.model.param.cq;

import com.acadiasoft.im.simm.model.DefaultSensitivity;
import com.acadiasoft.im.simm.model.imtree.identifiers.BucketClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.BucketType;
import com.acadiasoft.im.simm.model.imtree.identifiers.WeightingClass;
import com.acadiasoft.im.simm.model.param.SimmBucketCorrelation;
import com.acadiasoft.im.simm.model.param.SimmSensitivityCorrelation;
import org.apache.commons.lang3.StringUtils;
import java.math.BigDecimal;

/**
 * @author joe.peterson
 */
public class CreditQualifyingCorrelation1d implements SimmBucketCorrelation, SimmSensitivityCorrelation {

    public static final BigDecimal AGGREGATE_SAME = new BigDecimal("0.93");

    public static final BigDecimal AGGREGATE_DIFF = new BigDecimal("0.42");

    public static final BigDecimal RESIDUAL = new BigDecimal("0.5");

    private static final BigDecimal[][] CORRELATIONS = { { // 1
    // 1
    null, // 2
    new BigDecimal("0.36"), // 3
    new BigDecimal("0.38"), // 4
    new BigDecimal("0.35"), // 5
    new BigDecimal("0.37"), // 6
    new BigDecimal("0.33"), // 7
    new BigDecimal("0.36"), // 8
    new BigDecimal("0.31"), // 9
    new BigDecimal("0.32"), // 10
    new BigDecimal("0.33"), // 11
    new BigDecimal("0.32"), // 12
    new BigDecimal("0.3") }, { // 2
    // 1
    new BigDecimal("0.36"), // 2
    null, // 3
    new BigDecimal("0.46"), // 4
    new BigDecimal("0.44"), // 5
    new BigDecimal("0.45"), // 6
    new BigDecimal("0.43"), // 7
    new BigDecimal("0.33"), // 8
    new BigDecimal("0.36"), // 9
    new BigDecimal("0.38"), // 10
    new BigDecimal("0.39"), // 11
    new BigDecimal("0.4"), // 12
    new BigDecimal("0.36") }, { // 3
    // 1
    new BigDecimal("0.38"), // 2
    new BigDecimal("0.46"), // 3
    null, // 4
    new BigDecimal("0.49"), // 5
    new BigDecimal("0.49"), // 6
    new BigDecimal("0.47"), // 7
    new BigDecimal("0.34"), // 8
    new BigDecimal("0.36"), // 9
    new BigDecimal("0.41"), // 10
    new BigDecimal("0.42"), // 11
    new BigDecimal("0.43"), // 12
    new BigDecimal("0.39") }, { // 4
    // 1
    new BigDecimal("0.35"), // 2
    new BigDecimal("0.44"), // 3
    new BigDecimal("0.49"), // 4
    null, // 5
    new BigDecimal("0.48"), // 6
    new BigDecimal("0.48"), // 7
    new BigDecimal("0.31"), // 8
    new BigDecimal("0.34"), // 9
    new BigDecimal("0.38"), // 10
    new BigDecimal("0.42"), // 11
    new BigDecimal("0.41"), // 12
    new BigDecimal("0.37") }, { // 5
    // 1
    new BigDecimal("0.37"), // 2
    new BigDecimal("0.45"), // 3
    new BigDecimal("0.49"), // 4
    new BigDecimal("0.48"), // 5
    null, // 6
    new BigDecimal("0.48"), // 7
    new BigDecimal("0.33"), // 8
    new BigDecimal("0.35"), // 9
    new BigDecimal("0.39"), // 10
    new BigDecimal("0.42"), // 11
    new BigDecimal("0.43"), // 12
    new BigDecimal("0.38") }, { // 6
    // 1
    new BigDecimal("0.33"), // 2
    new BigDecimal("0.43"), // 3
    new BigDecimal("0.47"), // 4
    new BigDecimal("0.48"), // 5
    new BigDecimal("0.48"), // 6
    null, // 7
    new BigDecimal("0.29"), // 8
    new BigDecimal("0.32"), // 9
    new BigDecimal("0.36"), // 10
    new BigDecimal("0.39"), // 11
    new BigDecimal("0.4"), // 12
    new BigDecimal("0.35") }, { // 7
    // 1
    new BigDecimal("0.36"), // 2
    new BigDecimal("0.33"), // 3
    new BigDecimal("0.34"), // 4
    new BigDecimal("0.31"), // 5
    new BigDecimal("0.33"), // 6
    new BigDecimal("0.29"), // 7
    null, // 8
    new BigDecimal("0.28"), // 9
    new BigDecimal("0.32"), // 10
    new BigDecimal("0.31"), // 11
    new BigDecimal("0.3"), // 12
    new BigDecimal("0.28") }, { // 8
    // 1
    new BigDecimal("0.31"), // 2
    new BigDecimal("0.36"), // 3
    new BigDecimal("0.36"), // 4
    new BigDecimal("0.34"), // 5
    new BigDecimal("0.35"), // 6
    new BigDecimal("0.32"), // 7
    new BigDecimal("0.28"), // 8
    null, // 9
    new BigDecimal("0.33"), // 10
    new BigDecimal("0.34"), // 11
    new BigDecimal("0.33"), // 12
    new BigDecimal("0.3") }, { // 9
    // 1
    new BigDecimal("0.32"), // 2
    new BigDecimal("0.38"), // 3
    new BigDecimal("0.41"), // 4
    new BigDecimal("0.38"), // 5
    new BigDecimal("0.39"), // 6
    new BigDecimal("0.36"), // 7
    new BigDecimal("0.32"), // 8
    new BigDecimal("0.33"), // 9
    null, // 10
    new BigDecimal("0.38"), // 11
    new BigDecimal("0.36"), // 12
    new BigDecimal("0.34") }, { // 10
    // 1
    new BigDecimal("0.33"), // 2
    new BigDecimal("0.39"), // 3
    new BigDecimal("0.42"), // 4
    new BigDecimal("0.42"), // 5
    new BigDecimal("0.42"), // 6
    new BigDecimal("0.39"), // 7
    new BigDecimal("0.31"), // 8
    new BigDecimal("0.34"), // 9
    new BigDecimal("0.38"), // 10
    null, // 11
    new BigDecimal("0.38"), // 12
    new BigDecimal("0.36") }, { // 11
    // 1
    new BigDecimal("0.32"), // 2
    new BigDecimal("0.4"), // 3
    new BigDecimal("0.43"), // 4
    new BigDecimal("0.41"), // 5
    new BigDecimal("0.43"), // 6
    new BigDecimal("0.4"), // 7
    new BigDecimal("0.3"), // 8
    new BigDecimal("0.33"), // 9
    new BigDecimal("0.36"), // 10
    new BigDecimal("0.38"), // 11
    null, // 12
    new BigDecimal("0.35") }, { // 12
    // 1
    new BigDecimal("0.3"), // 2
    new BigDecimal("0.36"), // 3
    new BigDecimal("0.39"), // 4
    new BigDecimal("0.37"), // 5
    new BigDecimal("0.38"), // 6
    new BigDecimal("0.35"), // 7
    new BigDecimal("0.28"), // 8
    new BigDecimal("0.3"), // 9
    new BigDecimal("0.34"), // 10
    new BigDecimal("0.36"), // 11
    new BigDecimal("0.35"), // 12
    null } };

    @Override
    public BigDecimal getSensitivityCorrelation(WeightingClass si, WeightingClass sk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal getBucketCorrelation(BucketClass bi, BucketClass bk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
