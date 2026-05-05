package vg0;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes6.dex */
public interface e {
    Cipher a(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, NoSuchProviderException;

    KeyAgreement b(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    KeyFactory c(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    AlgorithmParameters e(String str) throws NoSuchAlgorithmException, NoSuchProviderException;
}
