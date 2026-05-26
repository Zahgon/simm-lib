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
package com.acadiasoft.im.simm.model.param;

import com.acadiasoft.im.simm.config.HoldingPeriod;
import com.acadiasoft.im.simm.config.SimmConfig;
import com.acadiasoft.im.simm.model.SensitivityIdentifier;
import com.acadiasoft.im.simm.model.imtree.identifiers.RiskClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.SensitivityClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.WeightingClass;
import com.acadiasoft.im.simm.model.param.cnq.CreditNonQualifyingRiskWeight;
import com.acadiasoft.im.simm.model.param.cnq.CreditNonQualifyingRiskWeight1d;
import com.acadiasoft.im.simm.model.param.commodity.CommodityRiskWeight;
import com.acadiasoft.im.simm.model.param.commodity.CommodityRiskWeight1d;
import com.acadiasoft.im.simm.model.param.cq.CreditQualifyingRiskWeight;
import com.acadiasoft.im.simm.model.param.cq.CreditQualifyingRiskWeight1d;
import com.acadiasoft.im.simm.model.param.equity.EquityRiskWeight;
import com.acadiasoft.im.simm.model.param.equity.EquityRiskWeight1d;
import com.acadiasoft.im.simm.model.param.fx.FXRiskWeight;
import com.acadiasoft.im.simm.model.param.fx.FXRiskWeight1d;
import com.acadiasoft.im.simm.model.param.interestrate.InterestRateRiskWeight;
import com.acadiasoft.im.simm.model.param.interestrate.InterestRateRiskWeight1d;
import java.math.BigDecimal;

public interface SimmRiskWeight {

    static BigDecimal get(SensitivityClass s, WeightingClass weightingClass, SimmConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static BigDecimal getForVolWeight(SensitivityIdentifier id, SimmConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimmRiskWeight fromRiskClass(RiskClass riskClass, HoldingPeriod period) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BigDecimal getDeltaRiskWeight(SensitivityIdentifier identifier);

    public BigDecimal getVegaRiskWeight(SensitivityIdentifier identifier);
}
