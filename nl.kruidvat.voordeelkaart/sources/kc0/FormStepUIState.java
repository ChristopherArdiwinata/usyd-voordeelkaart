package kc0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.forms.ext.MapExtKt;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l4.SnapshotStateMap;

/* JADX INFO: renamed from: kc0.y0, reason: from toString */
/* JADX INFO: compiled from: FormStepUIState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\r\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 JÈ\u0001\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\r\u0018\u00010\u00062\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00122\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t8\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R+\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b9\u00101\u001a\u0004\b:\u00103R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u00101\u001a\u0004\b9\u00103R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010;\u001a\u0004\b7\u0010$R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b8\u0010<\u001a\u0004\b=\u0010 R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u001a\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0016\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b5\u0010<\u001a\u0004\bA\u0010 R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u001f\u0010<\u001a\u0004\bB\u0010 R\u0013\u0010E\u001a\u0004\u0018\u00010C8F¢\u0006\u0006\u001a\u0004\b0\u0010D¨\u0006F"}, d2 = {"Lkc0/y0;", "", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "", "currentStepIndex", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "currentStepFields", "Ll4/w;", "", "updatedData", "originalData", "", "otherStepsData", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "errors", "errorString", "", "isStepValidated", "", "timestamp", "isSubmitted", "isLoading", "<init>", "(Lcom/ovolab/asw/consumer2/forms/models/Form;ILjava/util/List;Ll4/w;Ll4/w;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/Long;ZZ)V", "j", "()Ljava/util/Map;", "name", "g", "(Ljava/lang/String;)Ljava/lang/Object;", "l", "()Z", "a", "(Lcom/ovolab/asw/consumer2/forms/models/Form;ILjava/util/List;Ll4/w;Ll4/w;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZLjava/lang/Long;ZZ)Lkc0/y0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "h", "()Lcom/ovolab/asw/consumer2/forms/models/Form;", "b", "I", "getCurrentStepIndex", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ll4/w;", "k", "()Ll4/w;", "e", "i", "f", "getOtherStepsData", "Ljava/lang/String;", "Z", "n", "Ljava/lang/Long;", "getTimestamp", "()Ljava/lang/Long;", "o", "m", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "()Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class FormStepUIState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Form form;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int currentStepIndex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Field> currentStepFields;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final SnapshotStateMap<String, Object> updatedData;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final SnapshotStateMap<String, Object> originalData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<Map<String, Object>> otherStepsData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<FormError> errors;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final String errorString;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isStepValidated;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final Long timestamp;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isSubmitted;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    public FormStepUIState() {
        this(null, 0, null, null, null, null, null, null, false, null, false, false, 4095, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FormStepUIState b(FormStepUIState formStepUIState, Form form, int i11, List list, SnapshotStateMap snapshotStateMap, SnapshotStateMap snapshotStateMap2, List list2, List list3, String str, boolean z11, Long l11, boolean z12, boolean z13, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            form = formStepUIState.form;
        }
        if ((i12 & 2) != 0) {
            i11 = formStepUIState.currentStepIndex;
        }
        if ((i12 & 4) != 0) {
            list = formStepUIState.currentStepFields;
        }
        if ((i12 & 8) != 0) {
            snapshotStateMap = formStepUIState.updatedData;
        }
        if ((i12 & 16) != 0) {
            snapshotStateMap2 = formStepUIState.originalData;
        }
        if ((i12 & 32) != 0) {
            list2 = formStepUIState.otherStepsData;
        }
        if ((i12 & 64) != 0) {
            list3 = formStepUIState.errors;
        }
        if ((i12 & 128) != 0) {
            str = formStepUIState.errorString;
        }
        if ((i12 & 256) != 0) {
            z11 = formStepUIState.isStepValidated;
        }
        if ((i12 & 512) != 0) {
            l11 = formStepUIState.timestamp;
        }
        if ((i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0) {
            z12 = formStepUIState.isSubmitted;
        }
        if ((i12 & 2048) != 0) {
            z13 = formStepUIState.isLoading;
        }
        boolean z14 = z12;
        boolean z15 = z13;
        boolean z16 = z11;
        Long l12 = l11;
        List list4 = list3;
        String str2 = str;
        SnapshotStateMap snapshotStateMap3 = snapshotStateMap2;
        List list5 = list2;
        return formStepUIState.a(form, i11, list, snapshotStateMap, snapshotStateMap3, list5, list4, str2, z16, l12, z14, z15);
    }

    public final FormStepUIState a(Form form, int currentStepIndex, List<Field> currentStepFields, SnapshotStateMap<String, Object> updatedData, SnapshotStateMap<String, Object> originalData, List<? extends Map<String, ? extends Object>> otherStepsData, List<FormError> errors, String errorString, boolean isStepValidated, Long timestamp, boolean isSubmitted, boolean isLoading) {
        kotlin.jvm.internal.s.i(currentStepFields, "currentStepFields");
        kotlin.jvm.internal.s.i(updatedData, "updatedData");
        kotlin.jvm.internal.s.i(originalData, "originalData");
        return new FormStepUIState(form, currentStepIndex, currentStepFields, updatedData, originalData, otherStepsData, errors, errorString, isStepValidated, timestamp, isSubmitted, isLoading);
    }

    public final Step c() {
        List<Step> steps;
        Form form = this.form;
        if (form == null || (steps = form.getSteps()) == null) {
            return null;
        }
        return steps.get(this.currentStepIndex);
    }

    public final List<Field> d() {
        return this.currentStepFields;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getErrorString() {
        return this.errorString;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FormStepUIState)) {
            return false;
        }
        FormStepUIState formStepUIState = (FormStepUIState) other;
        return kotlin.jvm.internal.s.e(this.form, formStepUIState.form) && this.currentStepIndex == formStepUIState.currentStepIndex && kotlin.jvm.internal.s.e(this.currentStepFields, formStepUIState.currentStepFields) && kotlin.jvm.internal.s.e(this.updatedData, formStepUIState.updatedData) && kotlin.jvm.internal.s.e(this.originalData, formStepUIState.originalData) && kotlin.jvm.internal.s.e(this.otherStepsData, formStepUIState.otherStepsData) && kotlin.jvm.internal.s.e(this.errors, formStepUIState.errors) && kotlin.jvm.internal.s.e(this.errorString, formStepUIState.errorString) && this.isStepValidated == formStepUIState.isStepValidated && kotlin.jvm.internal.s.e(this.timestamp, formStepUIState.timestamp) && this.isSubmitted == formStepUIState.isSubmitted && this.isLoading == formStepUIState.isLoading;
    }

    public final List<FormError> f() {
        return this.errors;
    }

    public final Object g(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        SnapshotStateMap<String, Object> snapshotStateMap = this.updatedData;
        if (snapshotStateMap != null) {
            return snapshotStateMap.get(name);
        }
        return null;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Form getForm() {
        return this.form;
    }

    public int hashCode() {
        Form form = this.form;
        int iHashCode = (((((((((form == null ? 0 : form.hashCode()) * 31) + Integer.hashCode(this.currentStepIndex)) * 31) + this.currentStepFields.hashCode()) * 31) + this.updatedData.hashCode()) * 31) + this.originalData.hashCode()) * 31;
        List<Map<String, Object>> list = this.otherStepsData;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<FormError> list2 = this.errors;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.errorString;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isStepValidated)) * 31;
        Long l11 = this.timestamp;
        return ((((iHashCode4 + (l11 != null ? l11.hashCode() : 0)) * 31) + Boolean.hashCode(this.isSubmitted)) * 31) + Boolean.hashCode(this.isLoading);
    }

    public final SnapshotStateMap<String, Object> i() {
        return this.originalData;
    }

    public final Map<String, Object> j() {
        kotlin.jvm.internal.s0 s0Var = new kotlin.jvm.internal.s0(2);
        List<Map<String, Object>> list = this.otherStepsData;
        Map[] mapArr = list != null ? (Map[]) list.toArray(new Map[0]) : null;
        if (mapArr == null) {
            mapArr = new Map[0];
        }
        s0Var.b(mapArr);
        SnapshotStateMap<String, Object> snapshotStateMap = this.updatedData;
        Map<String, Object> mapN = snapshotStateMap != null ? snapshotStateMap.n() : null;
        if (mapN == null) {
            mapN = kotlin.collections.r0.i();
        }
        s0Var.a(mapN);
        return MapExtKt.mergeMultipleMaps((Map[]) s0Var.d(new Map[s0Var.c()]));
    }

    public final SnapshotStateMap<String, Object> k() {
        return this.updatedData;
    }

    public final boolean l() {
        boolean z11;
        boolean z12;
        SnapshotStateMap<String, Object> snapshotStateMap = this.updatedData;
        if (snapshotStateMap == null || this.originalData == null) {
            return false;
        }
        Set<Map.Entry<String, Object>> setEntrySet = snapshotStateMap.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            z11 = true;
        } else {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!kotlin.jvm.internal.s.e(entry.getValue(), this.originalData.get(entry.getKey()))) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
        }
        Set<Map.Entry<String, Object>> setEntrySet2 = this.originalData.entrySet();
        if ((setEntrySet2 instanceof Collection) && setEntrySet2.isEmpty()) {
            z12 = true;
        } else {
            Iterator<T> it2 = setEntrySet2.iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                if (!kotlin.jvm.internal.s.e(entry2.getValue(), this.updatedData.get(entry2.getKey()))) {
                    z12 = false;
                    break;
                }
            }
            z12 = true;
        }
        return (z11 && z12) ? false : true;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsStepValidated() {
        return this.isStepValidated;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final boolean getIsSubmitted() {
        return this.isSubmitted;
    }

    public String toString() {
        return "FormStepUIState(form=" + this.form + ", currentStepIndex=" + this.currentStepIndex + ", currentStepFields=" + this.currentStepFields + ", updatedData=" + this.updatedData + ", originalData=" + this.originalData + ", otherStepsData=" + this.otherStepsData + ", errors=" + this.errors + ", errorString=" + this.errorString + ", isStepValidated=" + this.isStepValidated + ", timestamp=" + this.timestamp + ", isSubmitted=" + this.isSubmitted + ", isLoading=" + this.isLoading + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FormStepUIState(Form form, int i11, List<Field> currentStepFields, SnapshotStateMap<String, Object> updatedData, SnapshotStateMap<String, Object> originalData, List<? extends Map<String, ? extends Object>> list, List<FormError> list2, String str, boolean z11, Long l11, boolean z12, boolean z13) {
        kotlin.jvm.internal.s.i(currentStepFields, "currentStepFields");
        kotlin.jvm.internal.s.i(updatedData, "updatedData");
        kotlin.jvm.internal.s.i(originalData, "originalData");
        this.form = form;
        this.currentStepIndex = i11;
        this.currentStepFields = currentStepFields;
        this.updatedData = updatedData;
        this.originalData = originalData;
        this.otherStepsData = list;
        this.errors = list2;
        this.errorString = str;
        this.isStepValidated = z11;
        this.timestamp = l11;
        this.isSubmitted = z12;
        this.isLoading = z13;
    }

    public /* synthetic */ FormStepUIState(Form form, int i11, List list, SnapshotStateMap snapshotStateMap, SnapshotStateMap snapshotStateMap2, List list2, List list3, String str, boolean z11, Long l11, boolean z12, boolean z13, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : form, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? kotlin.collections.u.n() : list, (i12 & 8) != 0 ? new SnapshotStateMap() : snapshotStateMap, (i12 & 16) != 0 ? new SnapshotStateMap() : snapshotStateMap2, (i12 & 32) != 0 ? null : list2, (i12 & 64) != 0 ? null : list3, (i12 & 128) != 0 ? null : str, (i12 & 256) != 0 ? false : z11, (i12 & 512) == 0 ? l11 : null, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? false : z12, (i12 & 2048) != 0 ? false : z13);
    }
}
