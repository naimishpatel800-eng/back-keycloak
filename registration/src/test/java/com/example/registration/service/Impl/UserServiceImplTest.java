        package com.example.registration.service.Impl;

        import com.example.registration.model.User;
        import com.example.registration.repository.UserRepository;
        import org.junit.jupiter.api.*;
        import org.junit.jupiter.api.extension.ExtendWith;
        import org.mockito.InjectMocks;
        import org.mockito.Mock;
        import org.mockito.junit.jupiter.MockitoExtension;

        import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.verify;
        import static org.mockito.Mockito.when;

        @ExtendWith(MockitoExtension.class)
        @DisplayName("user Test for all")
        class UserServiceImplTest {

            @Mock
            private UserRepository userRepository;

            @InjectMocks
            private UserServiceImpl userService;

            @DisplayName("BEFOREALL")
            @BeforeAll
            public static void init(){
                System.out.println("Before All");
            }

            @BeforeEach
            public   void initEachTest(){
                System.out.println("Before Each Test");
            }
            @Test
            void registerUserTest() {

                        User user = new User();

                user.setId(1L);
                user.setFirstName("Naimish");
                user.setPassword("112233");

                when(userRepository.save(user)).thenReturn(user);

                User savedUser = userService.registerUser(user);
                assertEquals(user.getFirstName(), savedUser.getFirstName());
                assertEquals(1,savedUser.getId());
                assertTrue(user.getId()==savedUser.getId());
                assertEquals("112233",savedUser.getPassword());
                verify(userRepository).save(user);
//                        assertEquals(3,savedUser.getId());
                    }


            @Test
            void test2(){
                System.out.println("Hello test 2");
            }

            @Test
            void test3(){
                System.out.println("Hello test 3");
            }

            @AfterAll
       public  static      void Destoy(){
                System.out.println("After All");
            }

            @AfterEach
            public   void DestoyOne(){
                System.out.println("After each test");
            }

        }