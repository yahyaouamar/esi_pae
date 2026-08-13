	public static void recentGames() {
		Calendar date = Calendar.getInstance();
		date.set(2014, Calendar.APRIL, 1);
	    List<Game> games = em.createQuery("SELECT g FROM Game g WHERE g.datePlayed>:date")
	                         .setParameter("date", date, TemporalType.DATE)
	                         .getResultList();
	    games.forEach( System.out::println );
	}
	
