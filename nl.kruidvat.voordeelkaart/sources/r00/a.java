package r00;

import com.ovolab.criteo.configuration.CriteoConfiguration;
import com.ovolab.criteo.configuration.CriteoDynamicConfiguration;
import i70.b0;
import i70.r0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nR\u0011\u0010\u0015\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010 \u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006!"}, d2 = {"Lr00/a;", "", "Lcom/ovolab/criteo/configuration/CriteoConfiguration;", "static", "<init>", "(Lcom/ovolab/criteo/configuration/CriteoConfiguration;)V", "", "value", "Ll30/j0;", "j", "(Z)V", "", "id", "h", "(Ljava/lang/String;)V", "cookies", "g", "enabled", "i", "a", "()Ljava/lang/String;", "criteoPartnerId", "f", "()Z", "offsiteEnabled", "d", "hasOneTrustPermission", "c", "customerId", "b", "customCookies", "e", "noLog", "criteo_release"}, k = 1, mv = {1, 9, 0})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CriteoConfiguration f64271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f64272b;

    public a(CriteoConfiguration criteoConfiguration) {
        s.i(criteoConfiguration, "static");
        this.f64271a = criteoConfiguration;
        this.f64272b = r0.a(new CriteoDynamicConfiguration(criteoConfiguration.getHasOneTrustPermission(), criteoConfiguration.getCustomerId(), criteoConfiguration.getCustomCookies(), criteoConfiguration.getNoLog()));
    }

    public final String a() {
        return this.f64271a.getCriteoPartnerId();
    }

    public final String b() {
        return ((CriteoDynamicConfiguration) this.f64272b.getValue()).getCustomCookies();
    }

    public final String c() {
        return ((CriteoDynamicConfiguration) this.f64272b.getValue()).getCustomerId();
    }

    public final boolean d() {
        return ((CriteoDynamicConfiguration) this.f64272b.getValue()).getHasOneTrustPermission();
    }

    public final boolean e() {
        return ((CriteoDynamicConfiguration) this.f64272b.getValue()).getNoLog();
    }

    public final boolean f() {
        return this.f64271a.getOffsiteEnabled();
    }

    public final void g(String cookies) {
        b0 b0Var = this.f64272b;
        while (true) {
            Object value = b0Var.getValue();
            String str = cookies;
            if (b0Var.d(value, CriteoDynamicConfiguration.copy$default((CriteoDynamicConfiguration) value, false, null, str, false, 11, null))) {
                return;
            } else {
                cookies = str;
            }
        }
    }

    public final void h(String id2) {
        b0 b0Var = this.f64272b;
        while (true) {
            Object value = b0Var.getValue();
            String str = id2;
            if (b0Var.d(value, CriteoDynamicConfiguration.copy$default((CriteoDynamicConfiguration) value, false, str, null, false, 13, null))) {
                return;
            } else {
                id2 = str;
            }
        }
    }

    public final void i(boolean enabled) {
        b0 b0Var = this.f64272b;
        while (true) {
            Object value = b0Var.getValue();
            boolean z11 = enabled;
            if (b0Var.d(value, CriteoDynamicConfiguration.copy$default((CriteoDynamicConfiguration) value, false, null, null, z11, 7, null))) {
                return;
            } else {
                enabled = z11;
            }
        }
    }

    public final void j(boolean value) {
        b0 b0Var = this.f64272b;
        while (true) {
            Object value2 = b0Var.getValue();
            boolean z11 = value;
            if (b0Var.d(value2, CriteoDynamicConfiguration.copy$default((CriteoDynamicConfiguration) value2, z11, null, null, false, 14, null))) {
                return;
            } else {
                value = z11;
            }
        }
    }
}
