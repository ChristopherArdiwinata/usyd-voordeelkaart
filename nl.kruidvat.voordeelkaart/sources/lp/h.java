package lp;

import androidx.view.result.ActivityResultLauncher;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.C3837g5;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import lp.x;

/* JADX INFO: compiled from: MutableMultiplePermissionsState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0014R\u001b\u0010\u001c\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0010\u0010\u001bR\u001b\u0010\u001e\u001a\u00020\f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0016\u0010\u001bR0\u0010'\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0 \u0018\u00010\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Llp/h;", "Llp/a;", "", "Llp/o;", "mutablePermissions", "<init>", "(Ljava/util/List;)V", "Ll30/j0;", "b", "()V", "", "", "", "permissionsStatus", "m", "(Ljava/util/Map;)V", "a", "Ljava/util/List;", "Llp/t;", "h", "()Ljava/util/List;", "permissions", "c", "Lz3/t5;", "i", "revokedPermissions", "d", "()Z", "allPermissionsGranted", "e", "shouldShowRationale", "Landroidx/activity/result/ActivityResultLauncher;", "", "f", "Landroidx/activity/result/ActivityResultLauncher;", "getLauncher$permissions_release", "()Landroidx/activity/result/ActivityResultLauncher;", "k", "(Landroidx/activity/result/ActivityResultLauncher;)V", "launcher", "permissions_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<o> mutablePermissions;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<t> permissions;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 revokedPermissions;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 allPermissionsGranted;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3928t5 shouldShowRationale;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActivityResultLauncher<String[]> launcher;

    public h(List<o> mutablePermissions) {
        kotlin.jvm.internal.s.i(mutablePermissions, "mutablePermissions");
        this.mutablePermissions = mutablePermissions;
        this.permissions = mutablePermissions;
        this.revokedPermissions = C3837g5.e(new z30.a() { // from class: lp.e
            @Override // z30.a
            public final Object invoke() {
                return h.j(this.f48758a);
            }
        });
        this.allPermissionsGranted = C3837g5.e(new z30.a() { // from class: lp.f
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(h.g(this.f48763a));
            }
        });
        this.shouldShowRationale = C3837g5.e(new z30.a() { // from class: lp.g
            @Override // z30.a
            public final Object invoke() {
                return Boolean.valueOf(h.l(this.f48768a));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(h hVar) {
        List<t> listH = hVar.h();
        if (listH != null && listH.isEmpty()) {
            return true;
        }
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            if (!e0.r(((t) it.next()).getStatus())) {
                return hVar.i().isEmpty();
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List j(h hVar) {
        List<t> listH = hVar.h();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (!kotlin.jvm.internal.s.e(((t) obj).getStatus(), x.b.f48797a)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(h hVar) {
        List<t> listH = hVar.h();
        if (listH != null && listH.isEmpty()) {
            return false;
        }
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            if (e0.q(((t) it.next()).getStatus())) {
                List<t> listH2 = hVar.h();
                if (listH2 != null && listH2.isEmpty()) {
                    return true;
                }
                for (t tVar : listH2) {
                    if (!e0.r(tVar.getStatus()) && !e0.q(tVar.getStatus())) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // lp.a
    /* JADX INFO: renamed from: a */
    public boolean getAllPermissionsGranted() {
        return ((Boolean) this.allPermissionsGranted.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // lp.a
    public void b() {
        ActivityResultLauncher<String[]> activityResultLauncher = this.launcher;
        if (activityResultLauncher == 0) {
            throw new IllegalStateException("ActivityResultLauncher cannot be null");
        }
        List<t> listH = h();
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listH, 10));
        Iterator<T> it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(((t) it.next()).getPermission());
        }
        activityResultLauncher.a(arrayList.toArray(new String[0]));
    }

    @Override // lp.a
    /* JADX INFO: renamed from: c */
    public boolean getShouldShowRationale() {
        return ((Boolean) this.shouldShowRationale.getValue()).booleanValue();
    }

    public List<t> h() {
        return this.permissions;
    }

    public List<t> i() {
        return (List) this.revokedPermissions.getValue();
    }

    public final void k(ActivityResultLauncher<String[]> activityResultLauncher) {
        this.launcher = activityResultLauncher;
    }

    public final void m(Map<String, Boolean> permissionsStatus) {
        Object next;
        kotlin.jvm.internal.s.i(permissionsStatus, "permissionsStatus");
        for (String str : permissionsStatus.keySet()) {
            Iterator<T> it = this.mutablePermissions.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (kotlin.jvm.internal.s.e(((o) next).getPermission(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            o oVar = (o) next;
            if (oVar != null && permissionsStatus.get(str) != null) {
                oVar.e();
            }
        }
    }
}
