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
package com.acadiasoft.im.simmple.engine;

import com.acadiasoft.im.base.fx.FxRate;
import com.acadiasoft.im.base.margin.ModelMargin;
import com.acadiasoft.im.base.margin.TotalMargin;
import com.acadiasoft.im.schedule.config.ScheduleCalculationType;
import com.acadiasoft.im.schedule.engine.Schedule;
import com.acadiasoft.im.schedule.models.ScheduleSensitivity;
import com.acadiasoft.im.simm.config.SimmCalculationType;
import com.acadiasoft.im.simm.engine.Simm;
import com.acadiasoft.im.simm.model.Sensitivity;
import com.acadiasoft.im.simmple.config.ImRole;
import com.acadiasoft.im.simmple.config.SimmpleCalculationType;
import com.acadiasoft.im.simmple.config.SimmpleConfig;
import com.acadiasoft.im.simmple.model.Crif;
import com.acadiasoft.im.simmple.model.utils.SimmpleResult;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Main functions of the library
 *
 * @author alec.stewart
 */
public class Simmple {

    // -------------------------- calculation functions ---------------------------
    // NOTE: post regulator applies to the pledgor, collect regulator applies to the secured
    public static SimmpleResult calculateWorstOf(List<Crif> crifs, SimmpleConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------- legacy calculation functions ------------------------
    public static SimmpleResult calculateWorstOf(List<Crif> crifs, String calculationCurrency, FxRate fx, String resultCurrency, ImRole role, SimmCalculationType simmType, BigDecimal netGrossRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimmpleResult calculateWorstOf(List<Crif> crifs, String calculationCurrency, FxRate fx, String resultCurrency, ImRole role, SimmCalculationType simmType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimmpleResult calculateScheduleWorstOf(List<Crif> crifs, FxRate fx, String resultCurrency, ImRole role, BigDecimal netGrossRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimmpleResult calculateScheduleWorstOf(List<Crif> crifs, FxRate fx, String resultCurrency, ImRole role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SimmpleResult calculateSimmWorstOf(List<Crif> crifs, String calculationCurrency, FxRate fx, String resultCurrency, ImRole role, SimmCalculationType simmType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
