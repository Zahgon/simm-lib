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
package com.acadiasoft.im.schedule.config;

import com.acadiasoft.im.base.fx.FxRate;
import com.acadiasoft.im.base.fx.NoConversionFxRate;
import java.math.BigDecimal;

public class DefaultScheduleConfigBuilder implements ScheduleConfigBuilder {

    private FxRate fxRate = new NoConversionFxRate();

    private ScheduleCalculationType calculationType = ScheduleCalculationType.WITH_PVS;

    private BigDecimal ngr = BigDecimal.ONE;

    @Override
    public ScheduleConfig build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleConfigBuilder fxRate(FxRate fx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleConfigBuilder scheduleCalculationType(ScheduleCalculationType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleConfigBuilder netGrossRate(BigDecimal ngr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FxRate fxRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ScheduleCalculationType scheduleCalculationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BigDecimal netGrossRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
