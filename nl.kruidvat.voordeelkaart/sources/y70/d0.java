package y70;

import com.adyen.threeds2.R;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import u70.l;
import w70.w0;

/* JADX INFO: compiled from: TreeJsonDecoder.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0012\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ly70/d0;", "Ly70/c;", "Lx70/b;", "json", "Lx70/b0;", "value", "", "polymorphicDiscriminator", "Lu70/f;", "polyDescriptor", "<init>", "(Lx70/b;Lx70/b0;Ljava/lang/String;Lu70/f;)V", "descriptor", "", "index", "", "F0", "(Lu70/f;I)Z", "C", "(Lu70/f;)I", "E", "()Z", "g0", "(Lu70/f;I)Ljava/lang/String;", "tag", "Lx70/h;", "m0", "(Ljava/lang/String;)Lx70/h;", "D0", "Lv70/c;", "d", "(Lu70/f;)Lv70/c;", "Ll30/j0;", "a", "(Lu70/f;)V", "h", "Lx70/b0;", "E0", "()Lx70/b0;", "i", "Lu70/f;", "j", "I", "position", "k", "Z", "forceNull", "kotlinx-serialization-json"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
class d0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final x70.b0 value;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final u70.f polyDescriptor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int position;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean forceNull;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(x70.b json, x70.b0 value, String str, u70.f fVar) {
        super(json, value, str, null);
        kotlin.jvm.internal.s.i(json, "json");
        kotlin.jvm.internal.s.i(value, "value");
        this.value = value;
        this.polyDescriptor = fVar;
    }

    private final boolean F0(u70.f descriptor, int index) {
        boolean z11 = (getJson().getConfiguration().getExplicitNulls() || descriptor.j(index) || !descriptor.g(index).b()) ? false : true;
        this.forceNull = z11;
        return z11;
    }

    @Override // v70.c
    public int C(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        while (this.position < descriptor.getElementsCount()) {
            int i11 = this.position;
            this.position = i11 + 1;
            String strA0 = a0(descriptor, i11);
            int i12 = this.position - 1;
            this.forceNull = false;
            if (A0().containsKey(strA0) || F0(descriptor, i12)) {
                if (this.configuration.getCoerceInputValues()) {
                    x70.b json = getJson();
                    boolean zJ = descriptor.j(i12);
                    u70.f fVarG = descriptor.g(i12);
                    if (!zJ || fVarG.b() || !(D0(strA0) instanceof x70.y)) {
                        if (kotlin.jvm.internal.s.e(fVarG.getKind(), l.b.f75371a)) {
                            if (fVarG.b() && (D0(strA0) instanceof x70.y)) {
                                return i12;
                            }
                            x70.h hVarD0 = D0(strA0);
                            x70.e0 e0Var = hVarD0 instanceof x70.e0 ? (x70.e0) hVarD0 : null;
                            String strE = e0Var != null ? x70.j.e(e0Var) : null;
                            if (strE == null) {
                                return i12;
                            }
                            int iJ = y.j(fVarG, json, strE);
                            boolean z11 = !json.getConfiguration().getExplicitNulls() && fVarG.b();
                            if (iJ != -3 || ((!zJ && !z11) || F0(descriptor, i12))) {
                            }
                        }
                    }
                }
                return i12;
            }
        }
        return -1;
    }

    public final x70.h D0(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        return (x70.h) A0().get(tag);
    }

    @Override // y70.c, v70.e
    public boolean E() {
        return !this.forceNull && super.E();
    }

    @Override // y70.c
    /* JADX INFO: renamed from: E0, reason: from getter and merged with bridge method [inline-methods] */
    public x70.b0 getValue() {
        return this.value;
    }

    @Override // y70.c, v70.c
    public void a(u70.f descriptor) {
        Set<String> setL;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (y.n(descriptor, getJson()) || (descriptor.getKind() instanceof u70.d)) {
            return;
        }
        y.o(descriptor, getJson());
        if (this.configuration.getUseAlternativeNames()) {
            Set<String> setA = w0.a(descriptor);
            Map map = (Map) x70.g0.a(getJson()).a(descriptor, y.g());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = a1.d();
            }
            setL = a1.l(setA, setKeySet);
        } else {
            setL = w0.a(descriptor);
        }
        for (String str : A0().keySet()) {
            if (!setL.contains(str) && !kotlin.jvm.internal.s.e(str, getPolymorphicDiscriminator())) {
                throw w.d(-1, "Encountered an unknown key '" + str + "' at element: " + j0() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) w.i(A0().toString(), 0, 1, null)));
            }
        }
    }

    @Override // y70.c, v70.e
    public v70.c d(u70.f descriptor) {
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        if (descriptor != this.polyDescriptor) {
            return super.d(descriptor);
        }
        x70.b json = getJson();
        x70.h hVarN0 = n0();
        String serialName = this.polyDescriptor.getSerialName();
        if (hVarN0 instanceof x70.b0) {
            return new d0(json, (x70.b0) hVarN0, getPolymorphicDiscriminator(), this.polyDescriptor);
        }
        throw w.e(-1, "Expected " + kotlin.jvm.internal.o0.c(x70.b0.class).u() + ", but had " + kotlin.jvm.internal.o0.c(hVarN0.getClass()).u() + " as the serialized body of " + serialName + " at element: " + j0(), hVarN0.toString());
    }

    @Override // w70.n1
    protected String g0(u70.f descriptor, int index) {
        Object next;
        kotlin.jvm.internal.s.i(descriptor, "descriptor");
        y.o(descriptor, getJson());
        String strE = descriptor.e(index);
        if (!this.configuration.getUseAlternativeNames() || A0().keySet().contains(strE)) {
            return strE;
        }
        Map<String, Integer> mapE = y.e(getJson(), descriptor);
        Iterator<T> it = A0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = mapE.get((String) next);
            if (num != null && num.intValue() == index) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // y70.c
    public x70.h m0(String tag) {
        kotlin.jvm.internal.s.i(tag, "tag");
        return (x70.h) kotlin.collections.r0.j(A0(), tag);
    }

    public /* synthetic */ d0(x70.b bVar, x70.b0 b0Var, String str, u70.f fVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar, b0Var, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? null : fVar);
    }
}
