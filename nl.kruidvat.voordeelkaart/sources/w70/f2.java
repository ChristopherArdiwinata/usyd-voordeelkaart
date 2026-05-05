package w70;

import com.adyen.threeds2.R;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u70.m;

/* JADX INFO: compiled from: PluginGeneratedSerialDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0018\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0003H\u0016¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010(R\u001a\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b/\u0010&R\u0016\u00100\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010.R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0003018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102R\"\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u000104018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00105R\u001e\u00108\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010=R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030?018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010@\u001a\u0004\bA\u0010BR!\u0010G\u001a\b\u0012\u0004\u0012\u00020\u0001018@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010FR\u001b\u0010J\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010@\u001a\u0004\bI\u0010&R\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00030R8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010S¨\u0006U"}, d2 = {"Lw70/f2;", "Lu70/f;", "Lw70/n;", "", "serialName", "Lw70/l0;", "generatedSerializer", "", "elementsCount", "<init>", "(Ljava/lang/String;Lw70/l0;I)V", "", "q", "()Ljava/util/Map;", "name", "", "isOptional", "Ll30/j0;", "o", "(Ljava/lang/String;Z)V", "index", "g", "(I)Lu70/f;", "j", "(I)Z", "", "", "f", "(I)Ljava/util/List;", "e", "(I)Ljava/lang/String;", "c", "(Ljava/lang/String;)I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "i", "b", "Lw70/l0;", "I", "d", "added", "", "[Ljava/lang/String;", "names", "", "[Ljava/util/List;", "propertiesAnnotations", "Ljava/util/List;", "classAnnotations", "", "h", "[Z", "elementsOptionality", "Ljava/util/Map;", "indices", "Ls70/b;", "Ll30/m;", "s", "()[Ls70/b;", "childSerializers", "k", "t", "()[Lu70/f;", "typeParameterDescriptors", "l", "u", "_hashCode", "Lu70/l;", "getKind", "()Lu70/l;", "kind", "getAnnotations", "()Ljava/util/List;", "annotations", "", "()Ljava/util/Set;", "serialNames", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class f2 implements u70.f, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String serialName;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l0<?> generatedSerializer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int elementsCount;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int added;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String[] names;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final List<Annotation>[] propertiesAnnotations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<Annotation> classAnnotations;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final boolean[] elementsOptionality;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Map<String, Integer> indices;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final l30.m childSerializers;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final l30.m typeParameterDescriptors;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l30.m _hashCode;

    public f2(String serialName, l0<?> l0Var, int i11) {
        kotlin.jvm.internal.s.i(serialName, "serialName");
        this.serialName = serialName;
        this.generatedSerializer = l0Var;
        this.elementsCount = i11;
        this.added = -1;
        String[] strArr = new String[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            strArr[i12] = "[UNINITIALIZED]";
        }
        this.names = strArr;
        int i13 = this.elementsCount;
        this.propertiesAnnotations = new List[i13];
        this.elementsOptionality = new boolean[i13];
        this.indices = kotlin.collections.r0.i();
        l30.q qVar = l30.q.PUBLICATION;
        this.childSerializers = l30.n.a(qVar, new z30.a() { // from class: w70.c2
            @Override // z30.a
            public final Object invoke() {
                return f2.r(this.f83271a);
            }
        });
        this.typeParameterDescriptors = l30.n.a(qVar, new z30.a() { // from class: w70.d2
            @Override // z30.a
            public final Object invoke() {
                return f2.v(this.f83282a);
            }
        });
        this._hashCode = l30.n.a(qVar, new z30.a() { // from class: w70.e2
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(f2.n(this.f83289a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int n(f2 f2Var) {
        return h2.b(f2Var, f2Var.t());
    }

    public static /* synthetic */ void p(f2 f2Var, String str, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        f2Var.o(str, z11);
    }

    private final Map<String, Integer> q() {
        HashMap map = new HashMap();
        int length = this.names.length;
        for (int i11 = 0; i11 < length; i11++) {
            map.put(this.names[i11], Integer.valueOf(i11));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s70.b[] r(f2 f2Var) {
        s70.b<?>[] bVarArrF;
        l0<?> l0Var = f2Var.generatedSerializer;
        return (l0Var == null || (bVarArrF = l0Var.f()) == null) ? i2.f83333a : bVarArrF;
    }

    private final s70.b<?>[] s() {
        return (s70.b[]) this.childSerializers.getValue();
    }

    private final int u() {
        return ((Number) this._hashCode.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u70.f[] v(f2 f2Var) {
        ArrayList arrayList;
        s70.b<?>[] bVarArrC;
        l0<?> l0Var = f2Var.generatedSerializer;
        if (l0Var == null || (bVarArrC = l0Var.c()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(bVarArrC.length);
            for (s70.b<?> bVar : bVarArrC) {
                arrayList.add(bVar.getDescriptor());
            }
        }
        return a2.b(arrayList);
    }

    @Override // w70.n
    public Set<String> a() {
        return this.indices.keySet();
    }

    @Override // u70.f
    public /* bridge */ boolean b() {
        return super.b();
    }

    @Override // u70.f
    public int c(String name) {
        kotlin.jvm.internal.s.i(name, "name");
        Integer num = this.indices.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // u70.f
    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getElementsCount() {
        return this.elementsCount;
    }

    @Override // u70.f
    public String e(int index) {
        return this.names[index];
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof f2)) {
            return false;
        }
        u70.f fVar = (u70.f) other;
        if (!kotlin.jvm.internal.s.e(getSerialName(), fVar.getSerialName()) || !Arrays.equals(t(), ((f2) other).t()) || getElementsCount() != fVar.getElementsCount()) {
            return false;
        }
        int elementsCount = getElementsCount();
        for (int i11 = 0; i11 < elementsCount; i11++) {
            if (!kotlin.jvm.internal.s.e(g(i11).getSerialName(), fVar.g(i11).getSerialName()) || !kotlin.jvm.internal.s.e(g(i11).getKind(), fVar.g(i11).getKind())) {
                return false;
            }
        }
        return true;
    }

    @Override // u70.f
    public List<Annotation> f(int index) {
        List<Annotation> list = this.propertiesAnnotations[index];
        return list == null ? kotlin.collections.u.n() : list;
    }

    @Override // u70.f
    public u70.f g(int index) {
        return s()[index].getDescriptor();
    }

    @Override // u70.f
    public List<Annotation> getAnnotations() {
        List<Annotation> list = this.classAnnotations;
        return list == null ? kotlin.collections.u.n() : list;
    }

    @Override // u70.f
    public u70.l getKind() {
        return m.a.f75372a;
    }

    @Override // u70.f
    /* JADX INFO: renamed from: h */
    public /* bridge */ boolean getIsInline() {
        return super.getIsInline();
    }

    public int hashCode() {
        return u();
    }

    @Override // u70.f
    /* JADX INFO: renamed from: i, reason: from getter */
    public String getSerialName() {
        return this.serialName;
    }

    @Override // u70.f
    public boolean j(int index) {
        return this.elementsOptionality[index];
    }

    public final void o(String name, boolean isOptional) {
        kotlin.jvm.internal.s.i(name, "name");
        String[] strArr = this.names;
        int i11 = this.added + 1;
        this.added = i11;
        strArr[i11] = name;
        this.elementsOptionality[i11] = isOptional;
        this.propertiesAnnotations[i11] = null;
        if (i11 == this.elementsCount - 1) {
            this.indices = q();
        }
    }

    public final u70.f[] t() {
        return (u70.f[]) this.typeParameterDescriptors.getValue();
    }

    public String toString() {
        return h2.c(this);
    }

    public /* synthetic */ f2(String str, l0 l0Var, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? null : l0Var, i11);
    }
}
