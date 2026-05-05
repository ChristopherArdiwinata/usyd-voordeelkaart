package rg0;

import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import java.security.BasicPermission;
import java.security.Permission;
import java.util.StringTokenizer;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class c extends BasicPermission {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f65824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65825b;

    public c(String str, String str2) {
        super(str, str2);
        this.f65824a = str2;
        this.f65825b = a(str2);
    }

    private int a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(j.f(str), " ,");
        int i11 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.equals("threadlocalecimplicitlyca")) {
                i11 |= 1;
            } else if (strNextToken.equals("ecimplicitlyca")) {
                i11 |= 2;
            } else if (strNextToken.equals("threadlocaldhdefaultparams")) {
                i11 |= 4;
            } else if (strNextToken.equals("dhdefaultparams")) {
                i11 |= 8;
            } else if (strNextToken.equals("acceptableeccurves")) {
                i11 |= 16;
            } else if (strNextToken.equals("additionalecparameters")) {
                i11 |= 32;
            } else if (strNextToken.equals(OTCCPAGeolocationConstants.ALL)) {
                i11 = 63;
            }
        }
        if (i11 != 0) {
            return i11;
        }
        throw new IllegalArgumentException("unknown permissions passed to mask");
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f65825b == cVar.f65825b && getName().equals(cVar.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        return this.f65824a;
    }

    public int hashCode() {
        return getName().hashCode() + this.f65825b;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof c) || !getName().equals(permission.getName())) {
            return false;
        }
        int i11 = this.f65825b;
        int i12 = ((c) permission).f65825b;
        return (i11 & i12) == i12;
    }
}
