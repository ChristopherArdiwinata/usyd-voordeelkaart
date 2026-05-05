package wx;

import android.content.Context;
import android.media.Image;
import android.os.RemoteException;
import android.util.Log;
import br.nk;
import br.xe;
import br.zh;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.mlkit.common.MlKitException;
import java.util.ArrayList;
import java.util.List;
import kq.q;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes4.dex */
final class p implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f84959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f84960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final br.i f84961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final nk f84962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private br.k f84963e;

    p(Context context, tx.b bVar, nk nkVar) {
        br.i iVar = new br.i();
        this.f84961c = iVar;
        this.f84960b = context;
        iVar.f10819a = bVar.a();
        this.f84962d = nkVar;
    }

    @Override // wx.l
    public final List a(xx.a aVar) throws MlKitException {
        zh[] zhVarArrV3;
        if (this.f84963e == null) {
            e();
        }
        br.k kVar = this.f84963e;
        if (kVar == null) {
            throw new MlKitException("Error initializing the legacy barcode scanner.", 14);
        }
        br.k kVar2 = (br.k) q.l(kVar);
        br.o oVar = new br.o(aVar.j(), aVar.f(), 0, 0L, yx.b.a(aVar.i()));
        try {
            int iE = aVar.e();
            if (iE == -1) {
                zhVarArrV3 = kVar2.v3(sq.d.t3(aVar.b()), oVar);
            } else if (iE == 17) {
                zhVarArrV3 = kVar2.u3(sq.d.t3(aVar.c()), oVar);
            } else if (iE == 35) {
                Image.Plane[] planeArr = (Image.Plane[]) q.l(aVar.h());
                oVar.f11047a = planeArr[0].getRowStride();
                zhVarArrV3 = kVar2.u3(sq.d.t3(planeArr[0].getBuffer()), oVar);
            } else {
                if (iE != 842094169) {
                    throw new MlKitException("Unsupported image format: " + aVar.e(), 3);
                }
                zhVarArrV3 = kVar2.u3(sq.d.t3(yx.c.d().c(aVar, false)), oVar);
            }
            ArrayList arrayList = new ArrayList();
            for (zh zhVar : zhVarArrV3) {
                arrayList.add(new ux.a(new o(zhVar), aVar.d()));
            }
            return arrayList;
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to detect with legacy barcode detector", 13, e11);
        }
    }

    @Override // wx.l
    public final boolean e() throws MlKitException {
        if (this.f84963e != null) {
            return false;
        }
        try {
            br.k kVarS1 = br.m.w(DynamiteModule.e(this.f84960b, DynamiteModule.f15173b, "com.google.android.gms.vision.dynamite").d("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator")).s1(sq.d.t3(this.f84960b), this.f84961c);
            this.f84963e = kVarS1;
            if (kVarS1 == null && !this.f84959a) {
                Log.d("LegacyBarcodeScanner", "Request optional module download.");
                rx.m.c(this.f84960b, "barcode");
                this.f84959a = true;
                b.e(this.f84962d, xe.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new MlKitException("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            b.e(this.f84962d, xe.NO_ERROR);
            return false;
        } catch (RemoteException e11) {
            throw new MlKitException("Failed to create legacy barcode detector.", 13, e11);
        } catch (DynamiteModule.LoadingException e12) {
            throw new MlKitException("Failed to load deprecated vision dynamite module.", 13, e12);
        }
    }

    @Override // wx.l
    public final void zzb() {
        br.k kVar = this.f84963e;
        if (kVar != null) {
            try {
                kVar.t3();
            } catch (RemoteException e11) {
                Log.e("LegacyBarcodeScanner", "Failed to release legacy barcode detector.", e11);
            }
            this.f84963e = null;
        }
    }
}
