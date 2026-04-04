package com.soundmap.backend.service;

import com.soundmap.backend.repository.SoundRepository;
import com.soundmap.backend.repository.UserRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class SoundServiceTest {

    @Mock
    SoundRepository soundRepository;

    @Mock
    UserRepository userRepository;

    @InjectMocks
    SoundService soundService;

    SoundServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createsServiceInstance() {
        assertNotNull(soundService);
    }
}
