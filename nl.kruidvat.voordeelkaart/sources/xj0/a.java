package xj0;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.collections.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import org.koin.core.error.ClosedScopeException;
import pj0.b;
import pj0.c;
import tj0.DefinitionParameters;
import uj0.d;

/* JADX INFO: compiled from: Scope.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00140\u001eH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b'\u0010(J!\u0010+\u001a\u00020\"2\u0012\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000)\"\u00020\u0000¢\u0006\u0004\b+\u0010,JC\u0010/\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010-j\u0004\u0018\u0001`.¢\u0006\u0004\b/\u00100J9\u00101\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00102\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b1\u0010\u0017J\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u00105R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u00106\u001a\u0004\b7\u00108R\u001b\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006¢\u0006\f\n\u0004\b/\u00109\u001a\u0004\b:\u00105R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR \u0010\r\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b:\u0010C\u0012\u0004\bE\u0010F\u001a\u0004\bD\u00103R*\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u00000Gj\b\u0012\u0004\u0012\u00020\u0000`H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010I\u001a\u0004\bJ\u0010KR*\u0010S\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bJ\u0010M\u0012\u0004\bR\u0010F\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020\u00010Tj\b\u0012\u0004\u0012\u00020\u0001`U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010VRH\u0010`\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001e\u0018\u00010Xj\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001e\u0018\u0001`Y8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bZ\u0010[\u0012\u0004\b_\u0010F\u001a\u0004\bZ\u0010\\\"\u0004\b]\u0010^R\u0016\u0010a\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010<R\u0011\u0010b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b?\u0010>¨\u0006c"}, d2 = {"Lxj0/a;", "", "Lorg/koin/mp/Lockable;", "Luj0/a;", "scopeQualifier", "", "Lorg/koin/core/scope/ScopeID;", "id", "", "isRoot", "Luj0/d;", "scopeArchetype", "Ljj0/a;", "_koin", "<init>", "(Luj0/a;Ljava/lang/String;ZLuj0/d;Ljj0/a;)V", "T", "Lg40/d;", "clazz", "qualifier", "Ltj0/a;", "parameters", "q", "(Lg40/d;Luj0/a;Ltj0/a;)Ljava/lang/Object;", "s", "(Luj0/a;Lg40/d;Ltj0/a;)Ljava/lang/Object;", "Loj0/d;", "instanceContext", "u", "(Ltj0/a;Loj0/d;)Ljava/lang/Object;", "Lkotlin/collections/m;", "p", "(Ltj0/a;)Lkotlin/collections/m;", "stack", "Ll30/j0;", "a", "(Lkotlin/collections/m;)V", "h", "()Lkotlin/collections/m;", "r", "(Loj0/d;)Ljava/lang/Object;", "", "scopes", "o", "([Lxj0/a;)V", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersDefinition;", "b", "(Lg40/d;Luj0/a;Lz30/a;)Ljava/lang/Object;", "m", "f", "()Ljj0/a;", "toString", "()Ljava/lang/String;", "Luj0/a;", "k", "()Luj0/a;", "Ljava/lang/String;", "e", "c", "Z", "n", "()Z", "d", "Luj0/d;", "j", "()Luj0/d;", "Ljj0/a;", "get_koin", "get_koin$annotations", "()V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "g", "()Ljava/util/ArrayList;", "linkedScopes", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "t", "(Ljava/lang/Object;)V", "getSourceValue$annotations", "sourceValue", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "_callbacks", "Ljava/lang/ThreadLocal;", "Lorg/koin/mp/ThreadLocal;", "i", "Ljava/lang/ThreadLocal;", "()Ljava/lang/ThreadLocal;", "setParameterStack$koin_core", "(Ljava/lang/ThreadLocal;)V", "getParameterStack$koin_core$annotations", "parameterStack", "_closed", "closed", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final uj0.a scopeQualifier;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean isRoot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final d scopeArchetype;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final jj0.a _koin;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<a> linkedScopes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Object sourceValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final LinkedHashSet<Object> _callbacks;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ThreadLocal<m<DefinitionParameters>> parameterStack;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean _closed;

    public /* synthetic */ a(uj0.a aVar, String str, boolean z11, d dVar, jj0.a aVar2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? null : dVar, aVar2);
    }

    private final void a(m<DefinitionParameters> stack) {
        stack.r();
        if (stack.isEmpty()) {
            ThreadLocal<m<DefinitionParameters>> threadLocal = this.parameterStack;
            if (threadLocal != null) {
                threadLocal.remove();
            }
            this.parameterStack = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object c(a aVar, g40.d dVar, uj0.a aVar2, z30.a aVar3, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            aVar2 = null;
        }
        if ((i11 & 4) != 0) {
            aVar3 = null;
        }
        return aVar.b(dVar, aVar2, aVar3);
    }

    private final m<DefinitionParameters> h() {
        m<DefinitionParameters> mVar;
        ThreadLocal<m<DefinitionParameters>> threadLocal = this.parameterStack;
        if (threadLocal != null && (mVar = threadLocal.get()) != null) {
            return mVar;
        }
        m<DefinitionParameters> mVar2 = new m<>();
        ThreadLocal<m<DefinitionParameters>> threadLocal2 = new ThreadLocal<>();
        this.parameterStack = threadLocal2;
        threadLocal2.set(mVar2);
        return mVar2;
    }

    private final m<DefinitionParameters> p(DefinitionParameters parameters) {
        m<DefinitionParameters> mVarH = h();
        mVarH.addFirst(parameters);
        return mVarH;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T q(g40.d<?> r9, uj0.a r10, tj0.DefinitionParameters r11) {
        /*
            r8 = this;
            jj0.a r0 = r8._koin
            pj0.c r0 = r0.getLogger()
            pj0.b r1 = pj0.b.DEBUG
            pj0.b r0 = r0.getLevel()
            int r0 = r0.compareTo(r1)
            if (r0 > 0) goto Lc0
            java.lang.String r0 = ""
            r2 = 39
            if (r10 == 0) goto L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = " with qualifier '"
            r3.append(r4)
            r3.append(r10)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            if (r3 != 0) goto L2f
        L2e:
            r3 = r0
        L2f:
            boolean r4 = r8.isRoot
            if (r4 == 0) goto L34
            goto L4a
        L34:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = " - scope:'"
            r0.append(r4)
            java.lang.String r4 = r8.id
            r0.append(r4)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L4a:
            jj0.a r4 = r8._koin
            pj0.c r4 = r4.getLogger()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "|- '"
            r5.append(r6)
            java.lang.String r7 = ak0.a.a(r9)
            r5.append(r7)
            r5.append(r2)
            r5.append(r3)
            r5.append(r0)
            java.lang.String r0 = "..."
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r4.b(r1, r0)
            y60.w$a r0 = y60.w.a.f90095a
            long r2 = r0.b()
            java.lang.Object r10 = r8.s(r10, r9, r11)
            y60.x r11 = new y60.x
            long r2 = y60.w.a.C1321a.h(r2)
            r0 = 0
            r11.<init>(r10, r2, r0)
            long r2 = r11.getDuration()
            jj0.a r10 = r8._koin
            pj0.c r10 = r10.getLogger()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            java.lang.String r9 = ak0.a.a(r9)
            r0.append(r9)
            java.lang.String r9 = "' in "
            r0.append(r9)
            double r2 = yj0.a.a(r2)
            r0.append(r2)
            java.lang.String r9 = " ms"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.b(r1, r9)
            java.lang.Object r9 = r11.b()
            return r9
        Lc0:
            java.lang.Object r9 = r8.s(r10, r9, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: xj0.a.q(g40.d, uj0.a, tj0.a):java.lang.Object");
    }

    private final <T> T r(oj0.d instanceContext) {
        return (T) this._koin.getResolver().b(this, instanceContext);
    }

    private final <T> T s(uj0.a qualifier, g40.d<?> clazz, DefinitionParameters parameters) throws ClosedScopeException {
        if (!this._closed) {
            return (T) u(parameters, new oj0.d(this._koin.getLogger(), this, clazz, qualifier, parameters));
        }
        throw new ClosedScopeException("Scope '" + this.id + "' is closed");
    }

    private final <T> T u(DefinitionParameters parameters, oj0.d instanceContext) {
        if (parameters == null) {
            return (T) r(instanceContext);
        }
        c logger = this._koin.getLogger();
        b bVar = b.DEBUG;
        if (logger.getLevel().compareTo(bVar) <= 0) {
            logger.b(bVar, "| >> parameters " + parameters);
        }
        m<DefinitionParameters> mVarP = p(parameters);
        try {
            return (T) r(instanceContext);
        } finally {
            this._koin.getLogger().a("| << parameters");
            a(mVarP);
        }
    }

    public final <T> T b(g40.d<?> clazz, uj0.a qualifier, z30.a<? extends DefinitionParameters> parameters) {
        s.i(clazz, "clazz");
        return (T) q(clazz, qualifier, parameters != null ? parameters.invoke() : null);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean get_closed() {
        return this._closed;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final jj0.a get_koin() {
        return this._koin;
    }

    public final ArrayList<a> g() {
        return this.linkedScopes;
    }

    public final ThreadLocal<m<DefinitionParameters>> i() {
        return this.parameterStack;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final d getScopeArchetype() {
        return this.scopeArchetype;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final uj0.a getScopeQualifier() {
        return this.scopeQualifier;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Object getSourceValue() {
        return this.sourceValue;
    }

    public final <T> T m(g40.d<?> clazz, uj0.a qualifier, DefinitionParameters parameters) {
        s.i(clazz, "clazz");
        return (T) q(clazz, qualifier, parameters);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsRoot() {
        return this.isRoot;
    }

    public final void o(a... scopes) {
        s.i(scopes, "scopes");
        if (this.isRoot) {
            throw new IllegalStateException("Can't add scope link to a root scope");
        }
        this.linkedScopes.addAll(0, n.i1(scopes));
    }

    public final void t(Object obj) {
        this.sourceValue = obj;
    }

    public String toString() {
        return "['" + this.id + "']";
    }

    public a(uj0.a scopeQualifier, String id2, boolean z11, d dVar, jj0.a _koin) {
        s.i(scopeQualifier, "scopeQualifier");
        s.i(id2, "id");
        s.i(_koin, "_koin");
        this.scopeQualifier = scopeQualifier;
        this.id = id2;
        this.isRoot = z11;
        this.scopeArchetype = dVar;
        this._koin = _koin;
        this.linkedScopes = new ArrayList<>();
        this._callbacks = new LinkedHashSet<>();
    }
}
