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

import com.acadiasoft.im.base.util.BigDecimalUtils;
import com.acadiasoft.im.simm.config.SimmConfig;
import com.acadiasoft.im.simm.model.imtree.identifiers.RiskClass;
import com.acadiasoft.im.simm.model.imtree.identifiers.SensitivityClass;
import com.acadiasoft.im.simm.model.param.SimmConcentrationThreshold;
import org.apache.commons.lang3.StringUtils;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ConcentrationRiskGroup implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final BigDecimal MM = new BigDecimal("1000000");

    private final SensitivityIdentifier identifier;

    private final BigDecimal concentrationRisk;

    private ConcentrationRiskGroup(SensitivityIdentifier identifier, BigDecimal concentrationRisk) {
        this.concentrationRisk = concentrationRisk.stripTrailingZeros();
        this.identifier = identifier;
    }

    public BigDecimal getConcentrationRisk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SensitivityIdentifier getIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RiskClass getRiskClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SensitivityClass getSensitivityClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConcentrationRiskGroup buildWithConcentrationOfOne(SensitivityIdentifier identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param concentrationGroup
     *          list of sensitivities all belonging to the same concentration class
     * @return concentration class of the input sensitivities
     */
    public static ConcentrationRiskGroup build(SensitivityIdentifier id, String thresholdIdentifier, List<Sensitivity> concentrationGroup, SimmConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConcentrationRiskGroup findConcentrationClass(SensitivityIdentifier identifier, Map<SensitivityIdentifier, ConcentrationRiskGroup> mapByIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal correlateClasses(ConcentrationRiskGroup k, ConcentrationRiskGroup i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
