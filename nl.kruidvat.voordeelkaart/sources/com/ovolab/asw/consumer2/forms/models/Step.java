package com.ovolab.asw.consumer2.forms.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.ext.FieldKt;
import com.ovolab.asw.consumer2.forms.ext.MapExtKt;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: Step.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00072\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0015\u001a\u00020\u00072\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0019\u0010\u0018JI\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJS\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f0\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010 J\u001d\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020#¢\u0006\u0004\b(\u0010)J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b0\u0010/J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u0010/J\u0012\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b2\u0010/JZ\u00103\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b5\u0010/J\u0010\u00106\u001a\u00020#HÖ\u0001¢\u0006\u0004\b6\u0010)J\u001a\u00108\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b8\u00109R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010:\u001a\u0004\b;\u0010+R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010<\u001a\u0004\b=\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\b?\u0010/R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010>\u001a\u0004\b@\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\bA\u0010/R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\bB\u0010/¨\u0006C"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/Step;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "fields", "", "popUp", "", "submit", OTUXParamsKeys.OT_UX_TITLE, "description1", "subtitle", "<init>", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "", "providedForm", "checkDeferred", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "validate", "(Ljava/util/Map;Z)Ljava/util/List;", "name", "searchFields", "getFieldByName", "(Ljava/lang/String;Ljava/util/List;)Lcom/ovolab/asw/consumer2/forms/models/Field;", "getFieldByNameOrDtoField", "map", "nestedFields", "ignoreHiddenFields", "mapDataToDto", "(Ljava/util/Map;Ljava/util/List;Z)Ljava/util/Map;", "whenDefined", "(Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Z)Ljava/util/Map;", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "copy", "(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/forms/models/Step;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getFields", "Z", "getPopUp", "Ljava/lang/String;", "getSubmit", "getTitle", "getDescription1", "getSubtitle", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Step implements Parcelable {
    public static final Parcelable.Creator<Step> CREATOR = new Creator();

    @SerializedName("description1")
    private final String description1;

    @SerializedName("fields")
    private final List<Field> fields;

    @SerializedName("popUp")
    private final boolean popUp;

    @SerializedName("submit")
    private final String submit;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    /* JADX INFO: compiled from: Step.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Step> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Step createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(Field.CREATOR.createFromParcel(parcel));
            }
            return new Step(arrayList, parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Step[] newArray(int i11) {
            return new Step[i11];
        }
    }

    /* JADX INFO: compiled from: Step.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FieldType.values().length];
            try {
                iArr[FieldType.MULTIVALUE_TOGGLER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Step(List<Field> fields, boolean z11, String str, String str2, String str3, String str4) {
        s.i(fields, "fields");
        this.fields = fields;
        this.popUp = z11;
        this.submit = str;
        this.title = str2;
        this.description1 = str3;
        this.subtitle = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Step copy$default(Step step, List list, boolean z11, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = step.fields;
        }
        if ((i11 & 2) != 0) {
            z11 = step.popUp;
        }
        if ((i11 & 4) != 0) {
            str = step.submit;
        }
        if ((i11 & 8) != 0) {
            str2 = step.title;
        }
        if ((i11 & 16) != 0) {
            str3 = step.description1;
        }
        if ((i11 & 32) != 0) {
            str4 = step.subtitle;
        }
        String str5 = str3;
        String str6 = str4;
        return step.copy(list, z11, str, str2, str5, str6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Field getFieldByName$default(Step step, String str, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = step.fields;
        }
        return step.getFieldByName(str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Field getFieldByNameOrDtoField$default(Step step, String str, List list, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = step.fields;
        }
        return step.getFieldByNameOrDtoField(str, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map mapDataToDto$default(Step step, Map map, List list, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = null;
        }
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return step.mapDataToDto(map, list, z11);
    }

    public static /* synthetic */ List validate$default(Step step, Map map, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return step.validate(map, z11);
    }

    public final List<Field> component1() {
        return this.fields;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPopUp() {
        return this.popUp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubmit() {
        return this.submit;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription1() {
        return this.description1;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final Step copy(List<Field> fields, boolean popUp, String submit, String title, String description1, String subtitle) {
        s.i(fields, "fields");
        return new Step(fields, popUp, submit, title, description1, subtitle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Step)) {
            return false;
        }
        Step step = (Step) other;
        return s.e(this.fields, step.fields) && this.popUp == step.popUp && s.e(this.submit, step.submit) && s.e(this.title, step.title) && s.e(this.description1, step.description1) && s.e(this.subtitle, step.subtitle);
    }

    public final String getDescription1() {
        return this.description1;
    }

    public final Field getFieldByName(String name, List<Field> searchFields) {
        Object next;
        s.i(name, "name");
        s.i(searchFields, "searchFields");
        Iterator<T> it = searchFields.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (s.e(((Field) next).getName(), name)) {
                break;
            }
        }
        Field field = (Field) next;
        if (field != null) {
            return field;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = searchFields.iterator();
        while (it2.hasNext()) {
            List<Field> fields = ((Field) it2.next()).getFields();
            if (fields == null) {
                fields = u.n();
            }
            u.D(arrayList, fields);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return getFieldByName(name, arrayList);
    }

    public final Field getFieldByNameOrDtoField(String name, List<Field> searchFields) {
        Object next;
        List<String> dtoFields;
        s.i(name, "name");
        s.i(searchFields, "searchFields");
        Iterator<T> it = searchFields.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Field field = (Field) next;
            if (s.e(field.getName(), name) || ((dtoFields = field.getDtoFields()) != null && dtoFields.contains(name))) {
                break;
            }
        }
        Field field2 = (Field) next;
        if (field2 != null) {
            return field2;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = searchFields.iterator();
        while (it2.hasNext()) {
            List<Field> fields = ((Field) it2.next()).getFields();
            if (fields == null) {
                fields = u.n();
            }
            u.D(arrayList, fields);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return getFieldByName(name, arrayList);
    }

    public final List<Field> getFields() {
        return this.fields;
    }

    public final boolean getPopUp() {
        return this.popUp;
    }

    public final String getSubmit() {
        return this.submit;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.fields.hashCode() * 31) + Boolean.hashCode(this.popUp)) * 31;
        String str = this.submit;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description1;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitle;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Map<String, Object> mapDataToDto(Map<String, ? extends Object> map, List<String> nestedFields, boolean ignoreHiddenFields) {
        List<Field> fields;
        List<Field> hiddenFields;
        List<String> dtoFields;
        s.i(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Field> list = this.fields;
        ArrayList<Field> arrayList = new ArrayList();
        for (Object obj : list) {
            if (FieldKt.checkDefined((Field) obj, map)) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Field fieldByName = getFieldByName(key, arrayList);
            if (fieldByName != null && (dtoFields = fieldByName.getDtoFields()) != null) {
                Iterator<T> it = dtoFields.iterator();
                while (it.hasNext()) {
                    MapExtKt.setDtoField(linkedHashMap, (String) it.next(), value);
                }
            }
        }
        if (!ignoreHiddenFields) {
            ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
            for (Field field : arrayList) {
                FieldType type = field.getType();
                j0 j0Var = null;
                if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) != 1) {
                    List<Field> hiddenFields2 = MapExtKt.getHiddenFields(field.getFields());
                    if (hiddenFields2 != null) {
                        MapExtKt.mapFields(hiddenFields2, linkedHashMap);
                        j0Var = j0.f45804a;
                    }
                } else if (s.e(map.get(field.getName()), Boolean.TRUE) && (hiddenFields = MapExtKt.getHiddenFields(field.getFields())) != null) {
                    MapExtKt.mapFields(hiddenFields, linkedHashMap);
                    j0Var = j0.f45804a;
                }
                arrayList2.add(j0Var);
            }
            List<Field> hiddenFields3 = MapExtKt.getHiddenFields(arrayList);
            if (hiddenFields3 != null) {
                MapExtKt.mapFields(hiddenFields3, linkedHashMap);
            }
        }
        if (nestedFields != null) {
            Iterator<T> it2 = nestedFields.iterator();
            while (it2.hasNext()) {
                Field fieldByName2 = getFieldByName((String) it2.next(), arrayList);
                if (fieldByName2 != null && (fields = fieldByName2.getFields()) != null) {
                    MapExtKt.mapFields(fields, linkedHashMap);
                }
            }
        }
        return r0.u(linkedHashMap);
    }

    public String toString() {
        return "Step(fields=" + this.fields + ", popUp=" + this.popUp + ", submit=" + this.submit + ", title=" + this.title + ", description1=" + this.description1 + ", subtitle=" + this.subtitle + ')';
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ovolab.asw.consumer2.forms.models.FormError> validate(java.util.Map<java.lang.String, ? extends java.lang.Object> r16, boolean r17) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.forms.models.Step.validate(java.util.Map, boolean):java.util.List");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Field> list = this.fields;
        dest.writeInt(list.size());
        Iterator<Field> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.popUp ? 1 : 0);
        dest.writeString(this.submit);
        dest.writeString(this.title);
        dest.writeString(this.description1);
        dest.writeString(this.subtitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Map mapDataToDto$default(Step step, Map map, List list, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            list = null;
        }
        if ((i11 & 8) != 0) {
            z11 = false;
        }
        return step.mapDataToDto(map, list, str, z11);
    }

    public /* synthetic */ Step(List list, boolean z11, String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, z11, str, str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> mapDataToDto(Map<String, ? extends Object> map, List<String> nestedFields, String whenDefined, boolean ignoreHiddenFields) {
        List arrayList;
        List<Field> fields;
        j0 j0Var;
        List<String> dtoFields;
        s.i(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (whenDefined != null && whenDefined.length() != 0) {
            List<Field> list = this.fields;
            arrayList = new ArrayList();
            for (Object obj : list) {
                List<String> whenDefined2 = ((Field) obj).getWhenDefined();
                if (whenDefined2 != null && whenDefined2.contains(whenDefined)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.fields;
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Field fieldByName = getFieldByName(key, arrayList);
            if (fieldByName != null && (dtoFields = fieldByName.getDtoFields()) != null) {
                Iterator<T> it = dtoFields.iterator();
                while (it.hasNext()) {
                    MapExtKt.setDtoField(linkedHashMap, (String) it.next(), value);
                }
            }
        }
        if (!ignoreHiddenFields) {
            ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                List<Field> hiddenFields = MapExtKt.getHiddenFields(((Field) it2.next()).getFields());
                if (hiddenFields != null) {
                    MapExtKt.mapFields(hiddenFields, linkedHashMap);
                    j0Var = j0.f45804a;
                } else {
                    j0Var = null;
                }
                arrayList2.add(j0Var);
            }
            List<Field> hiddenFields2 = MapExtKt.getHiddenFields(arrayList);
            if (hiddenFields2 != null) {
                MapExtKt.mapFields(hiddenFields2, linkedHashMap);
            }
        }
        if (nestedFields != null) {
            Iterator<T> it3 = nestedFields.iterator();
            while (it3.hasNext()) {
                Field fieldByName2 = getFieldByName((String) it3.next(), arrayList);
                if (fieldByName2 != null && (fields = fieldByName2.getFields()) != null) {
                    MapExtKt.mapFields(fields, linkedHashMap);
                }
            }
        }
        return r0.u(linkedHashMap);
    }
}
