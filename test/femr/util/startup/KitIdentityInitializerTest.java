package femr.util.startup;

import femr.business.services.core.IKitIdentityService;
import org.junit.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class KitIdentityInitializerTest {

    @Test
    public void initializesIdentityDuringConstruction() {
        IKitIdentityService kitIdentityService = mock(IKitIdentityService.class);
        when(kitIdentityService.getKitId())
                .thenReturn("5be2ed42-77f1-4c4f-9e2b-2c9ce8c6e3a1");

        new KitIdentityInitializer(kitIdentityService);

        verify(kitIdentityService).getKitId();
    }
}
