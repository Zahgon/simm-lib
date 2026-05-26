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
package com.acadiasoft.im.schedule.engine;

import com.acadiasoft.im.base.margin.ModelMargin;
import com.acadiasoft.im.base.margin.TotalMargin;
import com.acadiasoft.im.base.model.imtree.ImTree;
import com.acadiasoft.im.schedule.config.ScheduleCalculationType;
import com.acadiasoft.im.schedule.config.ScheduleConfig;
import com.acadiasoft.im.schedule.engine.margin.ScheduleMargin;
import com.acadiasoft.im.schedule.models.ScheduleNotional;
import com.acadiasoft.im.schedule.models.SchedulePv;
import com.acadiasoft.im.schedule.models.ScheduleSensitivity;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author alec.stewart
 * @author joe.peterson
 */
public class Schedule {

    // --------------------------- calculation functions -----------------------------
    public static ModelMargin calculate(List<ScheduleSensitivity> sensitivities, ScheduleConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // --------------------------- legacy functions -----------------------------
    public static BigDecimal calculate(List<ScheduleNotional> notionals, BigDecimal netGrossRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BigDecimal calculate(List<ScheduleNotional> notionals, List<SchedulePv> pvs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static ImTree calculateTree(List<ScheduleNotional> notionals, BigDecimal netGrossRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    public static ImTree calculateTree(List<ScheduleNotional> notionals, List<SchedulePv> pvs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ModelMargin calculateWithPvs(List<ScheduleNotional> notionals, List<SchedulePv> pvs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ModelMargin calculateWithoutPvs(List<ScheduleNotional> notionals, BigDecimal netGrossRate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
