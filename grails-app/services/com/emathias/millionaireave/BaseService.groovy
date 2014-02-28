package com.emathias.millionaireave

import org.apache.commons.lang.RandomStringUtils
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.openid.OpenIDAuthenticationToken
import org.springframework.stereotype.Service

@Service
public abstract class BaseService {

    public User getUser() {

		try {
			return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		} catch (Exception e) {
			User user = createAnonymousUser(RandomStringUtils.randomAlphanumeric(20)).save();
			OpenIDAuthenticationToken token = new OpenIDAuthenticationToken(user, user.getAuthorities(), "url", null);
			SecurityContextHolder.getContext().setAuthentication(token);
//			saveUser(user);
			return user;
		}

        // TEMP
//        if (User.count > 0) {
//            return User.findAll()[0];
//        }


//		try {
//			return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//		} catch (Exception e) {
//			User user = createAnonymousUser(RandomStringUtils.randomAlphanumeric(20));
//			OpenIDAuthenticationToken token = new OpenIDAuthenticationToken(user, user.getAuthorities(), "url", null);
//			SecurityContextHolder.getContext().setAuthentication(token);
//			saveUser(user);
//        return user
//		}
    }

    public User getUser(String username) {
        return User.get(username);
    }

    public void saveUser(User user) {
        user.save(flush: true);
    }

    public void initializeUser(User user) {
        user.setCash(10000);
        user.setTurn(0);
    }

    public User createAnonymousUser(String username) {
        User user = new User()
        user.setUsername(username)
        user.setFirstname("First")
        user.setLastname("Last")
        initializeUser(user)
		Role role = Role.findByAuthority(Roles.ANONYMOUS_USER)
		if (!role) {
			role = new Role(authority: Roles.ANONYMOUS_USER).save()
		}
		user.save()
		new UserRole(user: user, role: role).save()
//        user.roles = [new Role(authority: Roles.ANONYMOUS_USER)]
//        user.roles.add(new Role(role: Roles.ANONYMOUS_USER));
        return user;
    }
}
