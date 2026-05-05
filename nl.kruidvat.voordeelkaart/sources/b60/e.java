package b60;

import com.adjust.sdk.Constants;
import com.modiface.mfecommon.utils.h;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import m40.m;

/* JADX INFO: compiled from: JvmPrimitiveType.java */
/* JADX INFO: loaded from: classes5.dex */
public enum e {
    BOOLEAN(m.BOOLEAN, "boolean", "Z", "java.lang.Boolean"),
    CHAR(m.CHAR, "char", "C", "java.lang.Character"),
    BYTE(m.BYTE, "byte", "B", "java.lang.Byte"),
    SHORT(m.SHORT, "short", m20.a.f49005b, "java.lang.Short"),
    INT(m.INT, "int", "I", "java.lang.Integer"),
    FLOAT(m.FLOAT, "float", "F", "java.lang.Float"),
    LONG(m.LONG, Constants.LONG, "J", "java.lang.Long"),
    DOUBLE(m.DOUBLE, "double", m20.a.f49006c, "java.lang.Double");

    private final String desc;
    private final String name;
    private final m primitiveType;
    private final t50.c wrapperFqName;
    private static final Map<String, e> TYPE_BY_NAME = new HashMap();
    private static final Map<m, e> TYPE_BY_PRIMITIVE_TYPE = new EnumMap(m.class);
    private static final Map<String, e> TYPE_BY_DESC = new HashMap();
    private static final Set<String> WRAPPER_CLASS_INTERNAL_NAMES = new HashSet();
    private static final Map<String, String> OWNER_TO_BOXING_METHOD_DESCRIPTOR = new HashMap();

    static {
        for (e eVar : values()) {
            TYPE_BY_NAME.put(eVar.h(), eVar);
            TYPE_BY_PRIMITIVE_TYPE.put(eVar.i(), eVar);
            TYPE_BY_DESC.put(eVar.d(), eVar);
            String strReplace = eVar.wrapperFqName.a().replace(h.f20778d, '/');
            WRAPPER_CLASS_INTERNAL_NAMES.add(strReplace);
            OWNER_TO_BOXING_METHOD_DESCRIPTOR.put(strReplace, "(" + eVar.desc + ")L" + strReplace + ";");
        }
    }

    e(m mVar, String str, String str2, String str3) {
        if (mVar == null) {
            a(8);
        }
        if (str == null) {
            a(9);
        }
        if (str2 == null) {
            a(10);
        }
        if (str3 == null) {
            a(11);
        }
        this.primitiveType = mVar;
        this.name = str;
        this.desc = str2;
        this.wrapperFqName = new t50.c(str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r8) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b60.e.a(int):void");
    }

    public static e b(String str) {
        if (str == null) {
            a(3);
        }
        e eVar = TYPE_BY_NAME.get(str);
        if (eVar != null) {
            return eVar;
        }
        throw new AssertionError("Non-primitive type name passed: " + str);
    }

    public static e c(m mVar) {
        if (mVar == null) {
            a(5);
        }
        e eVar = TYPE_BY_PRIMITIVE_TYPE.get(mVar);
        if (eVar == null) {
            a(6);
        }
        return eVar;
    }

    public String d() {
        String str = this.desc;
        if (str == null) {
            a(14);
        }
        return str;
    }

    public String h() {
        String str = this.name;
        if (str == null) {
            a(13);
        }
        return str;
    }

    public m i() {
        m mVar = this.primitiveType;
        if (mVar == null) {
            a(12);
        }
        return mVar;
    }

    public t50.c j() {
        t50.c cVar = this.wrapperFqName;
        if (cVar == null) {
            a(15);
        }
        return cVar;
    }
}
