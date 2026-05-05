package wj0;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import oj0.d;

/* JADX INFO: compiled from: CoreResolver.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u0014\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J%\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R*\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00020\u00180\u0017j\b\u0012\u0004\u0012\u00020\u0018`\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lwj0/a;", "", "Ljj0/a;", "_koin", "<init>", "(Ljj0/a;)V", "T", "Lxj0/a;", "scope", "Loj0/d;", "instanceContext", "", "lookupParent", "c", "(Lxj0/a;Loj0/d;Z)Ljava/lang/Object;", "ctx", "f", "(Lxj0/a;Loj0/d;)Ljava/lang/Object;", "e", "a", "g", "b", "Ljj0/a;", "Ljava/util/ArrayList;", "Lwj0/c;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getExtendedResolution$koin_core", "()Ljava/util/ArrayList;", "extendedResolution", "koin-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final jj0.a _koin;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<c> extendedResolution;

    public a(jj0.a _koin) {
        s.i(_koin, "_koin");
        this._koin = _koin;
        this.extendedResolution = new ArrayList<>();
    }

    private final <T> T a(xj0.a scope, d ctx) {
        int size = scope.g().size();
        ArrayList<xj0.a> arrayListG = scope.g();
        Iterable<xj0.a> iterableA = arrayListG;
        if (size > 1) {
            iterableA = b.a(arrayListG);
        }
        for (xj0.a aVar : iterableA) {
            ctx.getLogger().a("|- ? " + ctx.getDebugTag() + " look in scope '" + aVar.getId() + '\'');
            T t11 = (T) c(aVar, !aVar.getIsRoot() ? ctx.h(aVar) : ctx, false);
            if (t11 != null) {
                return t11;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T c(xj0.a r7, oj0.d r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wj0.a.c(xj0.a, oj0.d, boolean):java.lang.Object");
    }

    static /* synthetic */ Object d(a aVar, xj0.a aVar2, d dVar, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return aVar.c(aVar2, dVar, z11);
    }

    private final <T> T e(xj0.a scope, d ctx) {
        if (scope.getIsRoot()) {
            return null;
        }
        ctx.getLogger().a("|- ? " + ctx.getDebugTag() + " look in other scopes");
        return (T) a(scope, ctx);
    }

    private final <T> T f(xj0.a scope, d ctx) {
        return (T) this._koin.getInstanceRegistry().h(ctx.getQualifier(), ctx.a(), scope.getScopeQualifier(), ctx);
    }

    private final <T> T g(xj0.a scope, d ctx) {
        for (c cVar : this.extendedResolution) {
            ctx.getLogger().a("|- ['" + cVar.getName() + "'] ?");
            T t11 = (T) cVar.a(scope, ctx);
            if (t11 != null) {
                return t11;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T b(xj0.a r8, oj0.d r9) throws org.koin.core.error.NoDefinitionFoundException {
        /*
            r7 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.s.i(r8, r0)
            java.lang.String r0 = "instanceContext"
            kotlin.jvm.internal.s.i(r9, r0)
            r5 = 4
            r6 = 0
            r4 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            java.lang.Object r8 = d(r1, r2, r3, r4, r5, r6)
            if (r8 != 0) goto L60
            uj0.a r8 = r3.getQualifier()
            r9 = 39
            if (r8 == 0) goto L34
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = " and qualifier '"
            r0.append(r1)
            r0.append(r8)
            r0.append(r9)
            java.lang.String r8 = r0.toString()
            if (r8 != 0) goto L36
        L34:
            java.lang.String r8 = ""
        L36:
            org.koin.core.error.NoDefinitionFoundException r0 = new org.koin.core.error.NoDefinitionFoundException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "No definition found for type '"
            r1.append(r2)
            g40.d r2 = r3.a()
            java.lang.String r2 = ak0.a.a(r2)
            r1.append(r2)
            r1.append(r9)
            r1.append(r8)
            java.lang.String r8 = ". Check your Modules configuration and add missing type and/or qualifier!"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L60:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: wj0.a.b(xj0.a, oj0.d):java.lang.Object");
    }
}
