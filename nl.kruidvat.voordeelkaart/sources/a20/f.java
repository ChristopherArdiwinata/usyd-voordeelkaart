package a20;

/* JADX INFO: compiled from: OS400FontDirFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends e {
    @Override // a20.e
    protected String[] b() {
        return new String[]{System.getProperty("user.home") + "/.fonts", "/QIBM/ProdData/OS400/Fonts"};
    }
}
