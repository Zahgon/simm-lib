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
package com.acadiasoft.im.simmple.model;

import static com.acadiasoft.im.simm.config.SimmCalculationType.SEGREGATED;
import static com.acadiasoft.im.simm.config.SimmCalculationType.UNSEGREGATED;
import static com.acadiasoft.im.simmple.util.StringUtils.containsIgnoreCase;
import com.acadiasoft.im.base.model.imtree.identifiers.ImModelClass;
import com.acadiasoft.im.schedule.models.DefaultScheduleSensitivity;
import com.acadiasoft.im.schedule.models.ScheduleSensitivity;
import com.acadiasoft.im.schedule.models.utils.ScheduleRiskType;
import com.acadiasoft.im.simm.config.SimmCalculationType;
import com.acadiasoft.im.simm.model.DefaultSensitivity;
import com.acadiasoft.im.simm.model.Sensitivity;
import com.acadiasoft.im.simm.model.imtree.identifiers.AddOnSubType;
import com.acadiasoft.im.simm.model.imtree.identifiers.RiskClass;
import com.acadiasoft.im.simmple.config.ImRole;
import com.acadiasoft.im.simmple.config.SimmpleConfig;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.StringUtils;

public interface Crif extends Sensitivity, ScheduleSensitivity {

    String SPACE_REGEX = "\\s+";

    String BRACKET_REGEX = "\\[(.*)]";

    String QUOTE_REGEX = "\"([^,]*)\"";

    String FIRST_CAPTURE_GROUP = "$1";

    String REGULATOR_DELIMITER = ",";

    String INCLUDED = "included";

    String BLANK_REGULATOR_STRING = "";

    String ALL_REGULATORS_STRING = "SIMMPLE_ALL_REGS_WILDCARD";

    public List<String> UNSEGREGATED_REGULATORS = Arrays.asList("SEC-unseg");

    public String getImModel();

    public String getPostRegulation();

    public String getCollectRegulation();

    // ---------------------- amount mapping methods -------------------------
    default Sensitivity convertSensitivityAmountForRole(SimmpleConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default ScheduleSensitivity convertScheduleAmountForRole(SimmpleConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------- im model class predicates ------------------------
    Predicate<Crif> isSimm = crif -> crif.getImModelIdentifier().equals(ImModelClass.SIMM);

    Predicate<Crif> isSchedule = crif -> crif.getImModelIdentifier().equals(ImModelClass.SCHEDULE);

    // -------------------- im model class methods ---------------------------
    String MODEL_OMITTED_FOR_NOTIONAL = "Tried to determine model from risk type since the model field was omitted, but the risk type was notional which could be either SIMM or SCHEDULE";

    String UNKNOWN_RISK_TYPE = "Unknown risk type found while trying to identify omitted model: [%s]!";

    default ImModelClass getImModelIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ------------------ methods for regulation --------------------------
    default String getRegulation(ImRole role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default String[] getRegulatorArray(ImRole role) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean containsRegulator(ImRole role, String toCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean filterBasedOnCalcType(String regulator, SimmCalculationType toCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Set<String> getRegulators(List<Crif> crifs, ImRole role, SimmCalculationType simmCalculationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
