package pu;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import uu.o;

/* JADX INFO: compiled from: CrashlyticsRemoteConfigListener.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lpu/e;", "Lvw/f;", "Luu/o;", "userMetadata", "<init>", "(Luu/o;)V", "Lvw/e;", "rolloutsState", "Ll30/j0;", "a", "(Lvw/e;)V", "Luu/o;", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements vw.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final o userMetadata;

    public e(o userMetadata) {
        s.i(userMetadata, "userMetadata");
        this.userMetadata = userMetadata;
    }

    @Override // vw.f
    public void a(vw.e rolloutsState) {
        s.i(rolloutsState, "rolloutsState");
        o oVar = this.userMetadata;
        Set<vw.d> setB = rolloutsState.b();
        s.h(setB, "getRolloutAssignments(...)");
        Set<vw.d> set = setB;
        ArrayList arrayList = new ArrayList(u.y(set, 10));
        for (vw.d dVar : set) {
            arrayList.add(uu.j.b(dVar.d(), dVar.b(), dVar.c(), dVar.f(), dVar.e()));
        }
        oVar.n(arrayList);
        g.f().b("Updated Crashlytics Rollout State");
    }
}
