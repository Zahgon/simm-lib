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

import com.acadiasoft.im.base.model.imtree.identifiers.BundleClass;
import com.acadiasoft.im.simm.model.param.fx.FXCurrencyVolatility;
import com.acadiasoft.im.simm.model.param.interestrate.InterestRateCurrencyVolatility;

public class BucketClass extends BundleClass {

    private static final long serialVersionUID = 1L;

    private final BucketType type;

    private final String bucketName;

    private BucketClass(BucketType type, String bucketName) {
        super(bucketName);
        this.bucketName = bucketName;
        this.type = type;
    }

    public BucketType getBucketType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBucketName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BucketClass determineBucketClass(RiskClass riskClass, String qualifier, String bucket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
