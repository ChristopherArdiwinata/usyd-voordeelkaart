package com.ovolab.asw.consumer2.forms.ext;

import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import x60.r;

/* JADX INFO: compiled from: MapExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001aA\u0010\r\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0013\u001a\u00020\u0005*\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\t*\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017\u001aQ\u0010\u001e\u001a\u00020\u00052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00182\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u001aj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010 \u001a\u00020\u00052\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00182\"\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u001aj\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002`\u001bH\u0002¢\u0006\u0004\b \u0010!\u001aE\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00182*\u0010#\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00180\"\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0018¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"", "", "", "key", "value", "Ll30/j0;", "setDtoField", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)V", "mutableMap", "", "keys", "", "position", "mergeMutableMap", "(Ljava/util/Map;Ljava/util/List;ILjava/lang/Object;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getHiddenFields", "(Ljava/util/List;)Ljava/util/List;", "dtoMap", "mapFields", "(Ljava/util/List;Ljava/util/Map;)V", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "getRequiredFields", "(Lcom/ovolab/asw/consumer2/forms/models/Step;)Ljava/util/List;", "", "source", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "target", "prefix", "flatten", "(Ljava/util/Map;Ljava/util/HashMap;Ljava/lang/String;)V", "explode", "(Ljava/util/Map;Ljava/util/HashMap;)V", "", "maps", "mergeMultipleMaps", "([Ljava/util/Map;)Ljava/util/Map;", "forms_appRelease"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class MapExtKt {
    private static final void explode(Map<String, ? extends Object> map, HashMap<String, Object> map2) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            List listP0 = r.P0(entry.getKey(), new String[]{"."}, false, 0, 6, null);
            HashMap map3 = map2;
            for (String str : u.k0(listP0, 1)) {
                if (map3.containsKey(str)) {
                    Object obj = map3.get(str);
                    if (obj instanceof Map) {
                        map3 = (HashMap) obj;
                    }
                }
                HashMap map4 = new HashMap();
                map3.put(str, map4);
                map3 = map4;
            }
            map3.put(u.E0(listP0), entry.getValue());
        }
    }

    private static final void flatten(Map<String, ? extends Object> map, HashMap<String, Object> map2, String str) {
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = str.length() > 0 ? str + h.f20778d + entry.getKey() : entry.getKey();
            if (entry.getValue() instanceof Map) {
                Object value = entry.getValue();
                s.g(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                flatten((Map) value, map2, key);
            } else {
                map2.put(key, entry.getValue());
            }
        }
    }

    static /* synthetic */ void flatten$default(Map map, HashMap map2, String str, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str = "";
        }
        flatten(map, map2, str);
    }

    public static final List<Field> getHiddenFields(List<Field> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Field) obj).getType() == FieldType.HIDDEN) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List<Field> getRequiredFields(Step step) {
        s.i(step, "<this>");
        List<Field> fields = step.getFields();
        ArrayList arrayList = new ArrayList();
        for (Object obj : fields) {
            if (((Field) obj).isRequired()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void mapFields(List<Field> list, Map<String, Object> dtoMap) {
        List<Field> hiddenFields;
        s.i(dtoMap, "dtoMap");
        if (list == null || (hiddenFields = getHiddenFields(list)) == null) {
            return;
        }
        for (Field field : hiddenFields) {
            List<String> dtoFields = field.getDtoFields();
            if (dtoFields != null) {
                for (String str : dtoFields) {
                    if (field.getDefaultValue() != null) {
                        if (s.e(field.getDefaultValue(), "true") || s.e(field.getDefaultValue(), "false")) {
                            setDtoField(dtoMap, str, Boolean.valueOf(Boolean.parseBoolean(field.getDefaultValue())));
                        } else {
                            setDtoField(dtoMap, str, field.getDefaultValue());
                        }
                    }
                }
            }
        }
    }

    public static final Map<String, Object> mergeMultipleMaps(Map<String, ? extends Object>... maps) {
        s.i(maps, "maps");
        HashMap map = new HashMap();
        for (Map<String, ? extends Object> map2 : maps) {
            HashMap map3 = new HashMap();
            flatten$default(map2, map3, null, 4, null);
            map.putAll(map3);
        }
        HashMap map4 = new HashMap();
        explode(map, map4);
        return map4;
    }

    public static final void mergeMutableMap(Map<String, Object> mutableMap, List<String> keys, int i11, Object value) {
        s.i(mutableMap, "mutableMap");
        s.i(keys, "keys");
        s.i(value, "value");
        if (i11 == keys.size() - 1) {
            mutableMap.put(keys.get(i11), value);
            return;
        }
        String str = keys.get(i11);
        Object obj = mutableMap.get(str);
        if ((u0.o(obj) ? (Map) obj : null) == null) {
            mutableMap.put(str, new LinkedHashMap());
        }
        Object obj2 = mutableMap.get(str);
        Map map = u0.o(obj2) ? (Map) obj2 : null;
        if (map != null) {
            mergeMutableMap(map, keys, i11 + 1, value);
        }
    }

    public static /* synthetic */ void mergeMutableMap$default(Map map, List list, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        mergeMutableMap(map, list, i11, obj);
    }

    public static final void setDtoField(Map<String, Object> map, String key, Object value) {
        s.i(map, "<this>");
        s.i(key, "key");
        s.i(value, "value");
        mergeMutableMap$default(map, r.P0(key, new String[]{"."}, false, 0, 6, null), 0, value, 4, null);
    }
}
