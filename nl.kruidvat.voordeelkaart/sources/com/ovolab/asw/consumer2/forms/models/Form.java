package com.ovolab.asw.consumer2.forms.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.forms.ext.MapExtKt;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import x60.r;
import z30.l;

/* JADX INFO: compiled from: Form.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016JC\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u00052\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020!¢\u0006\u0004\b&\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010*R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b.\u0010*¨\u0006/"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/Form;", "Landroid/os/Parcelable;", "", "id", "", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "steps", "submit", "submitMethod", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getRequiredFieldsForForm", "()Ljava/util/List;", "", "", "providedForm", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "checkRequiredFieldsForForm", "(Ljava/util/Map;)Ljava/util/List;", "step", "checkRequiredFieldsForStep", "(Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;)Ljava/util/List;", "", "checkRequiredField", "checkDeferred", "validateStep", "(Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;ZZ)Ljava/util/List;", "map", "stepToDto", "(Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;)Ljava/util/Map;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/List;", "getSteps", "getSubmit", "getSubmitMethod", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class Form implements Parcelable {
    public static final Parcelable.Creator<Form> CREATOR = new Creator();

    @SerializedName("id")
    private final String id;

    @SerializedName("steps")
    private final List<Step> steps;

    @SerializedName("submit")
    private final String submit;

    @SerializedName("submitMethod")
    private final String submitMethod;

    /* JADX INFO: compiled from: Form.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Form> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Form createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(Step.CREATOR.createFromParcel(parcel));
            }
            return new Form(string, arrayList, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Form[] newArray(int i11) {
            return new Form[i11];
        }
    }

    public Form(String id2, List<Step> steps, String submit, String submitMethod) {
        s.i(id2, "id");
        s.i(steps, "steps");
        s.i(submit, "submit");
        s.i(submitMethod, "submitMethod");
        this.id = id2;
        this.steps = steps;
        this.submit = submit;
        this.submitMethod = submitMethod;
    }

    private final List<FormError> checkRequiredFieldsForForm(Map<String, ? extends Object> providedForm) {
        List<Field> requiredFieldsForForm = getRequiredFieldsForForm();
        ArrayList arrayList = new ArrayList(u.y(requiredFieldsForForm, 10));
        Iterator<T> it = requiredFieldsForForm.iterator();
        while (it.hasNext()) {
            arrayList.add(((Field) it.next()).getName());
        }
        Set<String> setZ0 = u.Z0(u.p1(arrayList), providedForm.keySet());
        ArrayList arrayList2 = new ArrayList(u.y(setZ0, 10));
        for (String str : setZ0) {
            arrayList2.add(new FormError("RequiredField " + str + " is missing", str, false, null, null, 16, null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<FormError> checkRequiredFieldsForStep(Step step, Map<String, ? extends Object> providedForm) {
        Constraint constraint;
        Object next;
        List<Field> listN1 = u.n1(MapExtKt.getRequiredFields(step));
        final Set<String> setKeySet = providedForm.keySet();
        u.K(listN1, new l() { // from class: uy.a
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Form.checkRequiredFieldsForStep$lambda$3(setKeySet, (Field) obj));
            }
        });
        if (listN1.isEmpty()) {
            return u.n();
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : listN1) {
            List<Constraint> constraints = field.getConstraints();
            if (constraints != null) {
                Iterator<T> it = constraints.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((Constraint) next).isRequired()) {
                        break;
                    }
                }
                constraint = (Constraint) next;
            } else {
                constraint = null;
            }
            String errorMessage = constraint != null ? constraint.getErrorMessage() : null;
            if (errorMessage != null && !r.q0(errorMessage)) {
                formError = new FormError(constraint != null ? constraint.getErrorMessage() : null, field.getName(), true, constraint, null, 16, null);
            }
            if (formError != null) {
                arrayList.add(formError);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkRequiredFieldsForStep$lambda$3(Set set, Field it) {
        s.i(it, "it");
        return set.contains(it.getName());
    }

    private final List<Field> getRequiredFieldsForForm() {
        List<Step> list = this.steps;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.D(arrayList, MapExtKt.getRequiredFields((Step) it.next()));
        }
        return arrayList;
    }

    public static /* synthetic */ List validateStep$default(Form form, Step step, Map map, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        return form.validateStep(step, map, z11, z12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String getId() {
        return this.id;
    }

    public final List<Step> getSteps() {
        return this.steps;
    }

    public final String getSubmit() {
        return this.submit;
    }

    public final String getSubmitMethod() {
        return this.submitMethod;
    }

    public final Map<String, Object> stepToDto(Step step, Map<String, ? extends Object> map) {
        s.i(step, "step");
        s.i(map, "map");
        return Step.mapDataToDto$default(step, map, null, false, 6, null);
    }

    public final List<FormError> validateStep(Step step, Map<String, ? extends Object> providedForm, boolean checkRequiredField, boolean checkDeferred) {
        s.i(step, "step");
        s.i(providedForm, "providedForm");
        List<FormError> listN1 = u.n1(step.validate(providedForm, checkDeferred));
        return checkRequiredField ? u.P0(listN1, checkRequiredFieldsForStep(step, providedForm)) : listN1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.id);
        List<Step> list = this.steps;
        dest.writeInt(list.size());
        Iterator<Step> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeString(this.submit);
        dest.writeString(this.submitMethod);
    }
}
