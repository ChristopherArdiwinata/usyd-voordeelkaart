package q40;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: KotlinTarget.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    private static final Set<r> ALL_TARGET_SET;
    private static final List<r> ANNOTATION_CLASS_LIST;
    private static final List<r> CLASS_LIST;
    private static final List<r> COMPANION_OBJECT_LIST;
    public static final a Companion;
    private static final Set<r> DEFAULT_TARGET_SET;
    private static final List<r> ENUM_ENTRY_LIST;
    private static final List<r> ENUM_LIST;
    private static final List<r> FILE_LIST;
    private static final List<r> FUNCTION_LIST;
    private static final List<r> INTERFACE_LIST;
    private static final List<r> LOCAL_CLASS_LIST;
    private static final List<r> OBJECT_LIST;
    private static final List<r> PROPERTY_GETTER_LIST;
    private static final List<r> PROPERTY_SETTER_LIST;
    private static final Map<e, r> USE_SITE_MAPPING;
    private static final HashMap<String, r> map;
    private final String description;
    private final boolean isDefault;
    public static final r CLASS = new r("CLASS", 0, "class", false, 2, null);
    public static final r ANNOTATION_CLASS = new r("ANNOTATION_CLASS", 1, "annotation class", false, 2, null);
    public static final r TYPE_PARAMETER = new r("TYPE_PARAMETER", 2, "type parameter", false);
    public static final r PROPERTY = new r("PROPERTY", 3, "property", false, 2, null);
    public static final r FIELD = new r("FIELD", 4, "field", false, 2, null);
    public static final r LOCAL_VARIABLE = new r("LOCAL_VARIABLE", 5, "local variable", false, 2, null);
    public static final r VALUE_PARAMETER = new r("VALUE_PARAMETER", 6, "value parameter", false, 2, null);
    public static final r CONSTRUCTOR = new r("CONSTRUCTOR", 7, "constructor", false, 2, null);
    public static final r FUNCTION = new r("FUNCTION", 8, "function", false, 2, null);
    public static final r PROPERTY_GETTER = new r("PROPERTY_GETTER", 9, "getter", false, 2, null);
    public static final r PROPERTY_SETTER = new r("PROPERTY_SETTER", 10, "setter", false, 2, null);
    public static final r TYPE = new r("TYPE", 11, "type usage", false);
    public static final r EXPRESSION = new r("EXPRESSION", 12, "expression", false);
    public static final r FILE = new r("FILE", 13, "file", false);
    public static final r TYPEALIAS = new r("TYPEALIAS", 14, "typealias", false);
    public static final r TYPE_PROJECTION = new r("TYPE_PROJECTION", 15, "type projection", false);
    public static final r STAR_PROJECTION = new r("STAR_PROJECTION", 16, "star projection", false);
    public static final r PROPERTY_PARAMETER = new r("PROPERTY_PARAMETER", 17, "property constructor parameter", false);
    public static final r CLASS_ONLY = new r("CLASS_ONLY", 18, "class", false);
    public static final r OBJECT = new r("OBJECT", 19, "object", false);
    public static final r STANDALONE_OBJECT = new r("STANDALONE_OBJECT", 20, "standalone object", false);
    public static final r COMPANION_OBJECT = new r("COMPANION_OBJECT", 21, "companion object", false);
    public static final r INTERFACE = new r("INTERFACE", 22, "interface", false);
    public static final r ENUM_CLASS = new r("ENUM_CLASS", 23, "enum class", false);
    public static final r ENUM_ENTRY = new r("ENUM_ENTRY", 24, "enum entry", false);
    public static final r LOCAL_CLASS = new r("LOCAL_CLASS", 25, "local class", false);
    public static final r LOCAL_FUNCTION = new r("LOCAL_FUNCTION", 26, "local function", false);
    public static final r MEMBER_FUNCTION = new r("MEMBER_FUNCTION", 27, "member function", false);
    public static final r TOP_LEVEL_FUNCTION = new r("TOP_LEVEL_FUNCTION", 28, "top level function", false);
    public static final r MEMBER_PROPERTY = new r("MEMBER_PROPERTY", 29, "member property", false);
    public static final r MEMBER_PROPERTY_WITH_BACKING_FIELD = new r("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, "member property with backing field", false);
    public static final r MEMBER_PROPERTY_WITH_DELEGATE = new r("MEMBER_PROPERTY_WITH_DELEGATE", 31, "member property with delegate", false);
    public static final r MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new r("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 32, "member property without backing field or delegate", false);
    public static final r TOP_LEVEL_PROPERTY = new r("TOP_LEVEL_PROPERTY", 33, "top level property", false);
    public static final r TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD = new r("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, "top level property with backing field", false);
    public static final r TOP_LEVEL_PROPERTY_WITH_DELEGATE = new r("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, "top level property with delegate", false);
    public static final r TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE = new r("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, "top level property without backing field or delegate", false);
    public static final r BACKING_FIELD = new r("BACKING_FIELD", 37, "backing field", false, 2, null);
    public static final r INITIALIZER = new r("INITIALIZER", 38, "initializer", false);
    public static final r DESTRUCTURING_DECLARATION = new r("DESTRUCTURING_DECLARATION", 39, "destructuring declaration", false);
    public static final r LAMBDA_EXPRESSION = new r("LAMBDA_EXPRESSION", 40, "lambda expression", false);
    public static final r ANONYMOUS_FUNCTION = new r("ANONYMOUS_FUNCTION", 41, "anonymous function", false);
    public static final r OBJECT_LITERAL = new r("OBJECT_LITERAL", 42, "object literal", false);

    /* JADX INFO: compiled from: KotlinTarget.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = r30.b.a(rVarArrA);
        Companion = new a(null);
        map = new HashMap<>();
        for (r rVar : b()) {
            map.put(rVar.name(), rVar);
        }
        r30.a<r> aVarB = b();
        ArrayList arrayList = new ArrayList();
        for (r rVar2 : aVarB) {
            if (rVar2.isDefault) {
                arrayList.add(rVar2);
            }
        }
        DEFAULT_TARGET_SET = u.p1(arrayList);
        ALL_TARGET_SET = u.p1(b());
        r rVar3 = ANNOTATION_CLASS;
        r rVar4 = CLASS;
        ANNOTATION_CLASS_LIST = u.q(rVar3, rVar4);
        LOCAL_CLASS_LIST = u.q(LOCAL_CLASS, rVar4);
        CLASS_LIST = u.q(CLASS_ONLY, rVar4);
        r rVar5 = COMPANION_OBJECT;
        r rVar6 = OBJECT;
        COMPANION_OBJECT_LIST = u.q(rVar5, rVar6, rVar4);
        OBJECT_LIST = u.q(STANDALONE_OBJECT, rVar6, rVar4);
        INTERFACE_LIST = u.q(INTERFACE, rVar4);
        ENUM_LIST = u.q(ENUM_CLASS, rVar4);
        r rVar7 = ENUM_ENTRY;
        r rVar8 = PROPERTY;
        r rVar9 = FIELD;
        ENUM_ENTRY_LIST = u.q(rVar7, rVar8, rVar9);
        r rVar10 = PROPERTY_SETTER;
        PROPERTY_SETTER_LIST = u.e(rVar10);
        r rVar11 = PROPERTY_GETTER;
        PROPERTY_GETTER_LIST = u.e(rVar11);
        FUNCTION_LIST = u.e(FUNCTION);
        r rVar12 = FILE;
        FILE_LIST = u.e(rVar12);
        e eVar = e.CONSTRUCTOR_PARAMETER;
        r rVar13 = VALUE_PARAMETER;
        USE_SITE_MAPPING = r0.l(z.a(eVar, rVar13), z.a(e.FIELD, rVar9), z.a(e.PROPERTY, rVar8), z.a(e.FILE, rVar12), z.a(e.PROPERTY_GETTER, rVar11), z.a(e.PROPERTY_SETTER, rVar10), z.a(e.RECEIVER, rVar13), z.a(e.SETTER_PARAMETER, rVar13), z.a(e.PROPERTY_DELEGATE_FIELD, rVar9));
    }

    private r(String str, int i11, String str2, boolean z11) {
        this.description = str2;
        this.isDefault = z11;
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{CLASS, ANNOTATION_CLASS, TYPE_PARAMETER, PROPERTY, FIELD, LOCAL_VARIABLE, VALUE_PARAMETER, CONSTRUCTOR, FUNCTION, PROPERTY_GETTER, PROPERTY_SETTER, TYPE, EXPRESSION, FILE, TYPEALIAS, TYPE_PROJECTION, STAR_PROJECTION, PROPERTY_PARAMETER, CLASS_ONLY, OBJECT, STANDALONE_OBJECT, COMPANION_OBJECT, INTERFACE, ENUM_CLASS, ENUM_ENTRY, LOCAL_CLASS, LOCAL_FUNCTION, MEMBER_FUNCTION, TOP_LEVEL_FUNCTION, MEMBER_PROPERTY, MEMBER_PROPERTY_WITH_BACKING_FIELD, MEMBER_PROPERTY_WITH_DELEGATE, MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, TOP_LEVEL_PROPERTY, TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD, TOP_LEVEL_PROPERTY_WITH_DELEGATE, TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, BACKING_FIELD, INITIALIZER, DESTRUCTURING_DECLARATION, LAMBDA_EXPRESSION, ANONYMOUS_FUNCTION, OBJECT_LITERAL};
    }

    public static r30.a<r> b() {
        return $ENTRIES;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    /* synthetic */ r(String str, int i11, String str2, boolean z11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, str2, (i12 & 2) != 0 ? true : z11);
    }
}
