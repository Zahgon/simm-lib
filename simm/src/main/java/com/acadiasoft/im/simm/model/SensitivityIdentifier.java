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

import com.acadiasoft.im.simm.model.imtree.identifiers.*;
import org.apache.commons.lang3.StringUtils;
import java.io.Serializable;
import java.util.stream.Stream;

public interface SensitivityIdentifier extends Serializable {

    String getTradeId();

    String getProductClass();

    String getRiskType();

    String getQualifier();

    String getBucket();

    String getLabel1();

    String getLabel2();

    SensitivityClass getSensitivityClass();

    RiskClass getRiskIdentifier();

    // ------------------- default methods ---------------------------------
    String BAD_RISK_TYPE = "The risk type was null or empty when it was required";

    String BAD_QUALIFIER = "The qualifier was null or empty when it was required";

    String BAD_PRODUCT = "The product class was null or empty when it was required";

    default void checkSensitivityIdentifier(String productClass, String riskType, String qualifier, String bucket, String label1, String label2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isAddOn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isSimmStandard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String normalizeFxVegaQualifier(String qualifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ProductClass getProductIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default BucketClass getBucketIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SensitivityIdentifier getConcentrationRiskIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default SensitivityIdentifier determineRiskFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
